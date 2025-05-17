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
    public SolicitudOutputDTO create(SolicitudInputDTO solicitudInputDTO) {
        Hecho hecho = this.hechosRepositorio.getById(solicitudInputDTO.getIdHecho());
        if(hecho == null) {
            return null;
        }

        SolicitudEliminacion solicitud = new SolicitudEliminacion.Builder(
                solicitudInputDTO.getJustificacion(),
                hecho
        ).build();

        this.solicitudesRepositorio.save(solicitud);

        return SolicitudOutputDTO.toOutputDTOSolicitud(solicitud);
    }

    @Override
    public void deleteById(Long idSolicitud) {
        this.solicitudesRepositorio.deleteBySolicitud(this.solicitudesRepositorio.getById(idSolicitud));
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
}
