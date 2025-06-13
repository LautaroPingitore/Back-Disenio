package services.agregacion;

import models.dtos.input.PageInputDTO;

import models.dtos.input.agregacion.SolicitudInputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.agregacion.SolicitudOutputDTO;

public interface ISolicitudesEliminacionService {
    public SolicitudOutputDTO create(SolicitudInputDTO solicitudInputDTO);
    public void deleteById(Long idSolicitud);
    public PageOutputDTO getAllSolicitudes(PageInputDTO paginacion);
}
