package services.agregacion;

import models.dtos.input.PageInputDTO;

import models.dtos.input.SolicitudInputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.SolicitudOutputDTO;

public interface ISolicitudesEliminacionService {
    public SolicitudOutputDTO create(SolicitudInputDTO solicitudInputDTO);
    public void deleteById(Long idSolicitud);
    public PageOutputDTO getAllSolicitudes(PageInputDTO paginacion);
}
