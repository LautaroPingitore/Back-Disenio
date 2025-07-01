package services.agregacion.impl;

import models.dtos.input.PageInputDTO;
import models.dtos.input.agregacion.SolicitudInputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.agregacion.HechoAgregacionOutputDTO;
import models.dtos.output.agregacion.SolicitudOutputDTO;
import models.entities.Agregacion.EstadoSolicitud;
import models.entities.Agregacion.HechoAgregacion;
import models.entities.Agregacion.SolicitudEliminacion;
import models.entities.Agregacion.DetectorSpamTFIDF;
import models.entities.Dinamica.Rol;
import models.repositories.agregacion.IColeccionRepository;
import models.repositories.agregacion.ISolicitudEliminacioRepository;
import models.repositories.agregacion.IAgregacionHechoRepository;
import models.repositories.dinamica.IUsuarioRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import services.agregacion.ISolicitudesEliminacionService;

import java.util.ArrayList;
import java.util.List;

@Profile("Agregacion")
@Service
public class SolicitudesEliminacionService implements ISolicitudesEliminacionService {

    private ISolicitudEliminacioRepository solicitudesRepositorio;
    private IAgregacionHechoRepository hechosRepositorio;
    private IColeccionRepository collectionRepositorio;

    public SolicitudesEliminacionService(ISolicitudEliminacioRepository solicitudesRepositorio,
                                         IAgregacionHechoRepository hechosRepositorio,
                                         IColeccionRepository collectionRepositorio
    ) {
        this.solicitudesRepositorio = solicitudesRepositorio;
        this.hechosRepositorio = hechosRepositorio;
        this.collectionRepositorio = collectionRepositorio;
    }

    @Override
    public SolicitudOutputDTO create(SolicitudInputDTO solicitudInputDTO) {
        HechoAgregacion hecho = this.hechosRepositorio.getById(solicitudInputDTO.getIdHecho());
        if(hecho == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Hecho no existente"
            );
        }

        var detectorSpam = new DetectorSpamTFIDF();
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
        List<SolicitudOutputDTO> solicitudes = this.solicitudesRepositorio
                .getAllByPage(paginacion)
                .stream()
                .map(SolicitudOutputDTO::toOutputDTOSolicitud)
                .toList();

        return new PageOutputDTO(
                paginacion.getPage(),
                paginacion.getLimit(),
                this.solicitudesRepositorio.countAll(),
                new ArrayList<>(solicitudes)
        );
    }

    @Override
    public PageOutputDTO getAllByHecho(PageInputDTO paginacion, Long idHecho) {
        List<SolicitudOutputDTO> solicitudes = this.solicitudesRepositorio
                .getByIdHecho(paginacion, idHecho)
                .stream()
                .map(SolicitudOutputDTO::toOutputDTOSolicitud)
                .toList();

        return new PageOutputDTO(
                paginacion.getPage(),
                paginacion.getLimit(),
                solicitudes.size(),
                new ArrayList<>(solicitudes)
        );
    }

    @Override
    public SolicitudOutputDTO manejarSolicitud(Long idSolicitud, Boolean aceptada) {
        var solicitud = this.solicitudesRepositorio.getById(idSolicitud);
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

        solicitud.manejarSolicitud(aceptada);
        if(aceptada) {
            this.hechosRepositorio.update(solicitud.getHecho(), solicitud.getHecho().getId(), solicitud.getHecho().getCargaOrigen());
            var idColecciones = solicitud.getHecho().getColeccionesEnLasQueEsta();
            idColecciones.forEach(id -> {
                var coleccion = this.collectionRepositorio.getById(id);
                if(coleccion != null) {
                    coleccion.eliminarHecho(solicitud.getHecho().getId());
                    this.collectionRepositorio.save(coleccion);
                }
            });

            var solicitudesHecho = this.solicitudesRepositorio.getAllByIdHecho(solicitud.getHecho().getId());
            solicitudesHecho.forEach(s -> {
                if(s.getEstado().equals(EstadoSolicitud.PENDIENTE)) {
                    s.setEstado(EstadoSolicitud.TERMINADA);
                    this.solicitudesRepositorio.save(s);
                }
            });
        }
        this.solicitudesRepositorio.save(solicitud);

        return SolicitudOutputDTO.toOutputDTOSolicitud(solicitud);
    }
}
