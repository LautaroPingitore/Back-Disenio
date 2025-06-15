package models.repositories.dinamica;

import models.entities.Dinamica.SolicitudCambio;

import java.util.List;

public interface ISolicitudCambioRepository {
    public SolicitudCambio save(SolicitudCambio solicitudCambio);
    public SolicitudCambio getById(Long idSolicitud);
    public List<SolicitudCambio> getAllByHecho(Long idHecho);
    public Boolean deleteById(Long idSolicitud);
}
