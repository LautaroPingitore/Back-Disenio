package models.repositories;

import models.entities.Dinamica.SolicitudCambio;

public interface ISolicitudCambioRepository {
    public SolicitudCambio save(SolicitudCambio solicitudCambio);
    public SolicitudCambio getById(Long idSolicitud);
    public void deleteById(Long idSolicitud);
}
