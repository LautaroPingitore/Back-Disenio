package models.repositories.agregacion;

import models.dtos.input.PageInputDTO;
import models.entities.Agregacion.SolicitudEliminacion;

import java.util.List;

public interface ISolicitudEliminacioRepository {
    public SolicitudEliminacion save(SolicitudEliminacion solicitud);
    public Boolean deleteBySolicitud(SolicitudEliminacion solicitud);
    public List<SolicitudEliminacion> getAll();
    public List<SolicitudEliminacion> getAllByPage(PageInputDTO paginacion);
    public SolicitudEliminacion getById(Long id);
    public Integer countAll();
}
