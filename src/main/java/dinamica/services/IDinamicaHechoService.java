package dinamica.services;

import agregacion.models.dto.output.PageOutputDTO;
import dinamica.models.dto.input.DinamicaHechoInputDTO;
import dinamica.models.dto.input.SolicitudCambioInputDTO;
import dinamica.models.dto.output.DinamicaHechoOutputDTO;
import dinamica.models.dto.output.SolicitudCambioOutputDTO;
import dinamica.models.entities.EstadoSolicitud;
import dinamica.models.entities.HechoDinamica;
import dinamica.models.entities.pub_sub.Publicador;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IDinamicaHechoService extends Publicador {
    DinamicaHechoOutputDTO create(DinamicaHechoInputDTO hechoInputDTO, MultipartFile fichero);
    SolicitudCambioOutputDTO update(Long idHecho, SolicitudCambioInputDTO solicitudCambioInputDTO, Long idUsuario);
    PageOutputDTO getAllSolicitudes(Pageable paginacion, EstadoSolicitud estado);
    DinamicaHechoOutputDTO manejarSolicitud(Long idAdmin, Long idSolicitud, Boolean aceptado);
    Mono<Void> verificacionDiariaHechos();

    // Para tests
    String importarVariosHechos(List<DinamicaHechoInputDTO> hechosInputDTOS);
}
