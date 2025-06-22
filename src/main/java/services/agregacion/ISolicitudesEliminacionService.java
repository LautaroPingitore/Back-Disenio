package services.agregacion;

import models.dtos.input.PageInputDTO;

import models.dtos.input.agregacion.SolicitudInputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.agregacion.HechoAgregacionOutputDTO;
import models.dtos.output.agregacion.SolicitudOutputDTO;

public interface ISolicitudesEliminacionService {
    public SolicitudOutputDTO create(SolicitudInputDTO solicitudInputDTO);
    public PageOutputDTO getAllSolicitudes(PageInputDTO paginacion);
    public PageOutputDTO getAllByHecho(PageInputDTO paginacion, Long idHecho);
    public HechoAgregacionOutputDTO manejarSolicitud(Long idAdmin, Long idSolicitud, Boolean aceptada);
}
