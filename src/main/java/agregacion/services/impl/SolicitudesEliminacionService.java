package agregacion.services.impl;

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
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import agregacion.services.ISolicitudesEliminacionService;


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
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Hecho no existente"
            );
        }

        // tengo que consultarle a la base de datos los textos de spam y no spam para inicializar el detector
        var textosSpam = this.spamRepository.findAllByEsSpam(true).stream().map(TextoSpam::getTexto).toList();
        var textosNoSpam = this.spamRepository.findAllByEsSpam(false).stream().map(TextoSpam::getTexto).toList();

        var detectorSpam = new DetectorSpamTFIDF(textosSpam, textosNoSpam);
        if(detectorSpam.esSpam(solicitudInputDTO.getJustificacion())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La justificacion a sido detectada como spam"
            );
        }

        SolicitudEliminacion solicitud = new SolicitudEliminacion.Builder(
                solicitudInputDTO.getJustificacion(),
                hecho
        ).build();

        this.solicitudesRepositorio.save(solicitud);

        return SolicitudOutputDTO.toOutputDTOSolicitud(solicitud);
    }

    @Override
    public PageOutputDTO getAllSolicitudes(PageInputDTO paginacion) {
//        List<SolicitudOutputDTO> solicitudes = this.solicitudesRepositorio
//                .getAllByPage(paginacion)
//                .stream()
//                .map(SolicitudOutputDTO::toOutputDTOSolicitud)
//                .toList();
//
//        return new PageOutputDTO(
//                paginacion.getPage(),
//                paginacion.getLimit(),
//                this.solicitudesRepositorio.countAll(),
//                new ArrayList<>(solicitudes)
//        );
        return null;
    }

    @Override
    public PageOutputDTO getAllByHecho(PageInputDTO paginacion, Long idHecho) {
//        List<SolicitudOutputDTO> solicitudes = this.solicitudesRepositorio
//                .getByIdHecho(paginacion, idHecho)
//                .stream()
//                .map(SolicitudOutputDTO::toOutputDTOSolicitud)
//                .toList();
//
//        return new PageOutputDTO(
//                paginacion.getPage(),
//                paginacion.getLimit(),
//                solicitudes.size(),
//                new ArrayList<>(solicitudes)
//        );
        return null;
    }

//    @Override
//    public SolicitudOutputDTO manejarSolicitud(Long idSolicitud, Boolean aceptada) {
//        var solicitud = this.solicitudesRepositorio.findById(idSolicitud).orElse(null);
//        if(solicitud == null) {
//            throw new ResponseStatusException(
//                    HttpStatus.BAD_REQUEST,
//                    "Solicitud no existente"
//            );
//        }
//        if(!solicitud.getEstado().equals(EstadoSolicitud.PENDIENTE)) {
//            throw new ResponseStatusException(
//                    HttpStatus.BAD_REQUEST,
//                    "La solicitud ya a sido manejada"
//            );
//        }
//
//        solicitud.manejarSolicitud(aceptada);
//        if(aceptada) {
//            this.hechosRepositorio.save(solicitud.getHecho());
//            var colecciones = solicitud.getHecho().getColeccionesEnLasQueEsta();
//            colecciones.forEach( c -> {
//                var coleccion = this.coleccionRepositorio.findById(c.getId());
//                if(coleccion != null) {
//                    coleccion.eliminarHecho(solicitud.getHecho().getId());
//                    this.coleccionRepositorio.save(coleccion);
//                }
//            });
//
//            var solicitudesHecho = this.solicitudesRepositorio.findAllByIdHecho(solicitud.getHecho().getId());
//            solicitudesHecho.forEach(s -> {
//                if(s.getEstado().equals(EstadoSolicitud.PENDIENTE)) {
//                    s.setEstado(EstadoSolicitud.TERMINADA);
//                    this.solicitudesRepositorio.save(s);
//                }
//            });
//        }
//        this.solicitudesRepositorio.save(solicitud);
//
//        return SolicitudOutputDTO.toOutputDTOSolicitud(solicitud);
//    }

    @Override //estado A (Aceptada), R (Rechazada), S (Spam)
    public SolicitudOutputDTO manejarSolicitud(Long idSolicitud, char estado) {
        var solicitud = this.solicitudesRepositorio.findById(idSolicitud).orElse(null);
        if(solicitud == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Solicitud no existente"
            );
        }
        if(!solicitud.getEstado().equals(EstadoSolicitud.PENDIENTE)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La solicitud ya a sido manejada"
            );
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
