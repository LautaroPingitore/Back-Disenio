package models.repositories;

import models.entities.SolicitudEliminacion;

import java.util.List;

public interface ISolicitudEliminacioRepository {
    public void guardarSolicitudEliminacion(SolicitudEliminacion solicitud);
    public void eliminarSolicitudEliminacion(SolicitudEliminacion solicitud);
    public List<SolicitudEliminacion> obtenerSolicitudEliminacion();
    public SolicitudEliminacion obtenerSolicitudEliminacionPorId(Long id);
    public Integer countAll();
}
