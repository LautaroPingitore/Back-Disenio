package dinamica.services;

import dinamica.models.dto.input.DinamicaHechoInputDTO;
import dinamica.models.dto.input.SolicitudCambioInputDTO;
import dinamica.models.dto.output.DinamicaHechoOutputDTO;
import dinamica.models.dto.output.SolicitudCambioOutputDTO;
import dinamica.models.entities.HechoDinamica;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IDinamicaHechoService {
    public Mono<DinamicaHechoOutputDTO> create(DinamicaHechoInputDTO hechoInputDTO, Long idUsuario);
    public Mono<SolicitudCambioOutputDTO> update(Long idHecho, SolicitudCambioInputDTO solicitudCambioInputDTO, Long idUsuario);
    public Mono<Boolean> manejarSolicitudCambio(Long idSolicitu, boolean aceptado);
    public Mono<Void> actualizarEdicion(HechoDinamica hechoDinamica);
    public Mono<Void> verificacionDiariaHechos();
    public Mono<DinamicaHechoOutputDTO> manejarSolicitud(Long idAdmin, Long idSolicitud, Boolean aceptado);

    // Para tests
    public Mono<String> importarVariosHechos(List<DinamicaHechoInputDTO> hechosInputDTOS);
}
