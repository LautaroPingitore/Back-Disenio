package agregacion.services;

import Z_deprecados.dto.input.PageInputDTO;

import agregacion.models.dto.input.SolicitudInputDTO;
import Z_deprecados.dto.output.PageOutputDTO;
import agregacion.models.dto.output.SolicitudOutputDTO;

public interface ISolicitudesEliminacionService {
    public SolicitudOutputDTO create(SolicitudInputDTO solicitudInputDTO);
    public PageOutputDTO getAllSolicitudes(PageInputDTO paginacion);
    public PageOutputDTO getAllByHecho(PageInputDTO paginacion, Long idHecho);
    public SolicitudOutputDTO manejarSolicitud(Long idSolicitud, Boolean aceptada);
}
