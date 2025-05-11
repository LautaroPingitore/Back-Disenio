package services;

import models.dtos.input.PageInputDTO;

import models.dtos.output.PageOutputDTO;
import models.dtos.output.SolicitudOutputDTO;

public interface ISolicitudesEliminacionService {
    public SolicitudOutputDTO crearSolicitudEliminacion(Long idHecho, String motivo);
    public void eliminarSolicitudEliminacion(Long idSolicitud);
    public PageOutputDTO getAllSolicitudesEliminacion(PageInputDTO paginacion);
}
