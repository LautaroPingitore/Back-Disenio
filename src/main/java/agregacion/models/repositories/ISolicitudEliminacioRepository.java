package agregacion.models.repositories;

import Z_deprecados.dto.input.PageInputDTO;
import agregacion.models.entities.SolicitudEliminacion;

import java.util.List;

public interface ISolicitudEliminacioRepository {
    public SolicitudEliminacion save(SolicitudEliminacion solicitud);
    public List<SolicitudEliminacion> getAllByPage(PageInputDTO paginacion);
    public SolicitudEliminacion getById(Long id);
    public List<SolicitudEliminacion> getByIdHecho(PageInputDTO paginacion, Long id);
    public List<SolicitudEliminacion> getAllByIdHecho(Long id);
    public Integer countAll();
}
