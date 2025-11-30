package agregacion.services;

import agregacion.models.dto.input.SolicitudInputDTO;
import agregacion.models.dto.output.PageOutputDTO;
import agregacion.models.dto.output.SolicitudOutputDTO;
import agregacion.models.entities.EstadoSolicitud;
import org.springframework.data.domain.Pageable;

public interface ISolicitudesEliminacionService {
    SolicitudOutputDTO create(SolicitudInputDTO solicitudInputDTO);
    PageOutputDTO getAllSolicitudes(Pageable paginacion, EstadoSolicitud estado);
    PageOutputDTO getAllByHecho(Pageable paginacion, Long idHecho);
    SolicitudOutputDTO manejarSolicitud(Long idSolicitud, char estado);

    void inicializarDatosSpam();
    Boolean esTextoSpam(String texto);
}
