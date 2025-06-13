package services.agregacion.impl;

import models.dtos.input.PageInputDTO;
import models.dtos.input.agregacion.SolicitudInputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.agregacion.SolicitudOutputDTO;
import models.entities.*;
import models.entities.Agregacion.HechoAgregacion;
import models.entities.Agregacion.SolicitudEliminacion;
import models.entities.Agregacion.DetectorSpamTFIDF;
import models.repositories.IHechosRepository;
import models.repositories.ISolicitudEliminacioRepository;
import models.repositories.impl.agregacion.IAgregacionHechoRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import services.agregacion.ISolicitudesEliminacionService;

import java.util.ArrayList;
import java.util.List;

@Service
public class SolicitudesEliminacionService implements ISolicitudesEliminacionService {

    private ISolicitudEliminacioRepository solicitudesRepositorio;
    private IAgregacionHechoRepository hechosRepositorio;

    public SolicitudesEliminacionService(ISolicitudEliminacioRepository solicitudesRepositorio,
                                         IAgregacionHechoRepository hechosRepositorio) {
        this.solicitudesRepositorio = solicitudesRepositorio;
        this.hechosRepositorio = hechosRepositorio;
    }



    @Override
    public SolicitudOutputDTO create(SolicitudInputDTO solicitudInputDTO) {
        HechoAgregacion hecho = this.hechosRepositorio.getById(solicitudInputDTO.getIdHecho());
        if(hecho == null) {
            return null;
        }

        var detectorSpam = new DetectorSpamTFIDF();
        if(detectorSpam.esSpam(solicitudInputDTO.getJustificacion())) {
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
