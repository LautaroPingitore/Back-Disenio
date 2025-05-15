package services.impl;

import models.dtos.LugarDTO;
import models.dtos.input.PageInputDTO;
import models.dtos.input.SolicitudInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.SolicitudOutputDTO;
import models.entities.*;
import models.repositories.IHechosRepository;
import models.repositories.ISolicitudEliminacioRepository;
import org.springframework.stereotype.Service;
import services.ISolicitudesEliminacionService;

import java.util.ArrayList;
import java.util.List;

@Service
public class SolicitudesEliminacionService implements ISolicitudesEliminacionService {

    private ISolicitudEliminacioRepository solicitudesRepositorio;
    private IHechosRepository hechosRepositorio;

    public SolicitudesEliminacionService(ISolicitudEliminacioRepository solicitudesRepositorio, IHechosRepository hechosRepositorio) {
        this.solicitudesRepositorio = solicitudesRepositorio;
        this.hechosRepositorio = hechosRepositorio;
    }



    @Override
    public SolicitudOutputDTO crearSolicitudEliminacion(SolicitudInputDTO solicitudInputDTO) {
        Hecho hecho = this.hechosRepositorio.obtenerHechoPorId(solicitudInputDTO.getIdHecho());
        if(hecho == null) {
            return null;
        }

        SolicitudEliminacion solicitud = new SolicitudEliminacion.Builder(
                solicitudInputDTO.getJustificacion(),
                hecho
        ).build();

        this.solicitudesRepositorio.guardarSolicitudEliminacion(solicitud);

        return toOutputDTOSolicitud(solicitud);
    }

    private SolicitudOutputDTO toOutputDTOSolicitud(SolicitudEliminacion solicitud) {
        SolicitudOutputDTO solicitudOutputDTO = new SolicitudOutputDTO();
        solicitudOutputDTO.setId(solicitud.getId());
        solicitudOutputDTO.setJustificacion(solicitud.getJustificacion());
        solicitudOutputDTO.setEstado(solicitud.getEstado());

        HechoOutputDTO hechoOutputDTO = toOutputDTO(solicitud.getHecho());
        solicitudOutputDTO.setHecho(hechoOutputDTO);
        return solicitudOutputDTO;

    }

    private HechoOutputDTO toOutputDTO(Hecho hecho) {
        HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
        hechoOutputDTO.setId(hecho.getId());
        hechoOutputDTO.setTitulo(hecho.getTitulo());
        hechoOutputDTO.setDescripcion(hecho.getDescripcion());
        hechoOutputDTO.setIdCategoria(hecho.getCategoria().getId());
        hechoOutputDTO.setFechaAcontecimiento(hecho.getFechaAcontecimiento().toString());
        hechoOutputDTO.setCargaOrigen(hecho.getCargaOrigen().toString());
        hechoOutputDTO.setIdEtiquetas(hecho.getEtiquetas()
                .stream()
                .map(Etiqueta::getId)
                .toList());
        hechoOutputDTO.setArchivosMultimedia(hecho.getMultimedia());


        LugarDTO lugar = new LugarDTO();
        lugar.setLatitud(hecho.getLugar().getLatitud());
        lugar.setLongitud(hecho.getLugar().getLongitud());
        lugar.setIdPais(hecho.getLugar().getPais().getId());

        hechoOutputDTO.setLugar(lugar);
        return hechoOutputDTO;
    }

    @Override
    public void eliminarSolicitudEliminacion(Long idSolicitud) {
        this.solicitudesRepositorio.eliminarSolicitudEliminacion(this.solicitudesRepositorio.obtenerSolicitudEliminacionPorId(idSolicitud));
    }

    @Override
    public PageOutputDTO getAllSolicitudesEliminacion(PageInputDTO paginacion) {
        List<SolicitudOutputDTO> solicitudes = this.solicitudesRepositorio.obtenerSolicitudEliminacion()
                .stream().map(this::toOutputDTOSolicitud).toList();

        return new PageOutputDTO(
                paginacion.getPage(),
                paginacion.getLimit(),
                this.solicitudesRepositorio.countAll(),
                new ArrayList<>(solicitudes)
        );
    }
}
