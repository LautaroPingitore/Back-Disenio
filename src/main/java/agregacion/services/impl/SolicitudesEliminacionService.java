package agregacion.services.impl;

import _exceptions.BadRequestException;
import _exceptions.NotFoundException;
import agregacion.models.dto.input.PageInputDTO;
import agregacion.models.dto.input.SolicitudInputDTO;
import agregacion.models.dto.output.PageOutputDTO;
import agregacion.models.dto.output.SolicitudOutputDTO;
import agregacion.models.entities.EstadoSolicitud;
import agregacion.models.entities.HechoAgregacion;
import agregacion.models.entities.SolicitudEliminacion;
import agregacion.models.entities.Spam.DetectorSpamTFIDF;
import agregacion.models.entities.Spam.TextoSpam;
import agregacion.models.repositories.IColeccionRepository;
import agregacion.models.repositories.ISolicitudEliminacioRepository;
import agregacion.models.repositories.IAgregacionHechoRepository;
import agregacion.models.repositories.ISpamRepository;
import org.apache.catalina.Store;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import agregacion.services.ISolicitudesEliminacionService;

import java.util.ArrayList;
import java.util.List;


@Service
public class SolicitudesEliminacionService implements ISolicitudesEliminacionService {

    private ISolicitudEliminacioRepository solicitudesRepositorio;
    private IAgregacionHechoRepository hechosRepositorio;
    private IColeccionRepository coleccionRepositorio;
    private ISpamRepository spamRepository;

    public SolicitudesEliminacionService(ISolicitudEliminacioRepository solicitudesRepositorio,
                                         IAgregacionHechoRepository hechosRepositorio,
                                         IColeccionRepository coleccionRepositorio,
                                            ISpamRepository spamRepository
    ) {
        this.solicitudesRepositorio = solicitudesRepositorio;
        this.hechosRepositorio = hechosRepositorio;
        this.coleccionRepositorio = coleccionRepositorio;
        this.spamRepository = spamRepository;
    }

    @Override
    public SolicitudOutputDTO create(SolicitudInputDTO solicitudInputDTO) {
        HechoAgregacion hecho = this.hechosRepositorio.findById(solicitudInputDTO.getIdHecho()).orElse(null);
        if(hecho == null) {
            throw new NotFoundException("Hecho no existente");
        }

        // tengo que consultarle a la base de datos los textos de spam y no spam para inicializar el detector
        var textosSpam = this.spamRepository.findAllByEsSpam(true).stream().map(TextoSpam::getTexto).toList();
        var textosNoSpam = this.spamRepository.findAllByEsSpam(false).stream().map(TextoSpam::getTexto).toList();

        var detectorSpam = new DetectorSpamTFIDF(textosSpam, textosNoSpam);
        if(detectorSpam.esSpam(solicitudInputDTO.getJustificacion())) {
            throw new BadRequestException("Justificación considerada spam");
        }

        SolicitudEliminacion solicitud = new SolicitudEliminacion.Builder(
                solicitudInputDTO.getJustificacion(),
                hecho
        ).build();

        this.solicitudesRepositorio.save(solicitud);

        return SolicitudOutputDTO.toOutputDTOSolicitud(solicitud);
    }

    @Override
    public PageOutputDTO getAllSolicitudes(Pageable paginacion, EstadoSolicitud estado) {
        List<SolicitudOutputDTO> solicitudesDTO = List.of();
        Long totalElementos = 0L;

        if(estado != null) {
            solicitudesDTO = this.solicitudesRepositorio.findAllByEstado(estado, paginacion)
                    .stream()
                    .map(SolicitudOutputDTO::toOutputDTOSolicitud)
                    .toList();

            totalElementos = this.solicitudesRepositorio.countAllByEstado(estado);
        } else {
            solicitudesDTO = this.solicitudesRepositorio.findAll(paginacion)
                    .stream()
                    .map(SolicitudOutputDTO::toOutputDTOSolicitud)
                    .toList();

            totalElementos = this.solicitudesRepositorio.count();
        }
        var totalPaginas = (int) Math.ceil((double) totalElementos / paginacion.getPageSize());

        return new PageOutputDTO(
                totalPaginas,
                totalElementos,
                paginacion.getPageNumber(),
                new ArrayList<>(solicitudesDTO)
        );
    }

    @Override
    public PageOutputDTO getAllByHecho(Pageable paginacion, Long idHecho) {
        var sol = this.solicitudesRepositorio.findAllByHechoId(idHecho, paginacion);
        var solDto = sol.stream().map(SolicitudOutputDTO::toOutputDTOSolicitud).toList();
        var total = this.solicitudesRepositorio.countAllByHecho_Id(idHecho);
        var totalPaginas = (int) Math.ceil((double) total / paginacion.getPageSize());

        return new PageOutputDTO(
                totalPaginas,
                total,
                paginacion.getPageNumber(),
                new ArrayList<>(solDto)
        );
    }

    @Override //estado A (Aceptada), R (Rechazada), S (Spam)
    public SolicitudOutputDTO manejarSolicitud(Long idSolicitud, char estado) {
        var solicitud = this.solicitudesRepositorio.findById(idSolicitud).orElse(null);
        if(solicitud == null) {
            throw new NotFoundException("Solicitud no existente");
        }
        if(!solicitud.getEstado().equals(EstadoSolicitud.PENDIENTE)) {
            throw new BadRequestException("La solicitud ya ha sido gestionada");
        }
        TextoSpam textoSpam;
        switch (estado) {
            case 'A':
                solicitud.manejarSolicitud(true);
                this.hechosRepositorio.save(solicitud.getHecho());
                var colecciones = solicitud.getHecho().getColeccionesEnLasQueEsta();
                colecciones.forEach( c -> {
                    var coleccion = this.coleccionRepositorio.findById(c.getId());
                    if(coleccion != null) {
                        coleccion.eliminarHecho(solicitud.getHecho().getId());
                        this.coleccionRepositorio.save(coleccion);
                    }
                });

                var solicitudesHecho = this.solicitudesRepositorio.findAllByHechoId(solicitud.getHecho().getId());
                solicitudesHecho.forEach(s -> {
                    if(s.getEstado().equals(EstadoSolicitud.PENDIENTE)) {
                        s.setEstado(EstadoSolicitud.TERMINADA);
                        this.solicitudesRepositorio.save(s);
                    }
                });
                    textoSpam = new TextoSpam(solicitud.getJustificacion(), false);
                this.spamRepository.save(textoSpam);
                break;
            case 'R':
                solicitud.manejarSolicitud(false);
                 textoSpam = new TextoSpam(solicitud.getJustificacion(), false);
                this.spamRepository.save(textoSpam);
                break;
            case 'S':
                solicitud.manejarSolicitud(false);
                 textoSpam = new TextoSpam(solicitud.getJustificacion(), true);
                this.spamRepository.save(textoSpam);
                break;
                }
                this.solicitudesRepositorio.save(solicitud);

                return SolicitudOutputDTO.toOutputDTOSolicitud(solicitud);
    }
}
