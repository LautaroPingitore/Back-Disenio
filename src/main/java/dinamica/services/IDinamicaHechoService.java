package dinamica.services;

import dinamica.models.dto.input.DinamicaHechoInputDTO;
import dinamica.models.dto.input.SolicitudCambioInputDTO;
import dinamica.models.dto.output.DinamicaHechoOutputDTO;
import dinamica.models.dto.output.SolicitudCambioOutputDTO;
import dinamica.models.entities.HechoDinamica;
import dinamica.models.entities.pub_sub.Publicador;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IDinamicaHechoService extends Publicador {
    public Mono<DinamicaHechoOutputDTO> create(DinamicaHechoInputDTO hechoInputDTO, Long idUsuario);
    public Mono<SolicitudCambioOutputDTO> update(Long idHecho, SolicitudCambioInputDTO solicitudCambioInputDTO, Long idUsuario);
    public Mono<Void> verificacionDiariaHechos();
    public Mono<DinamicaHechoOutputDTO> manejarSolicitud(Long idAdmin, Long idSolicitud, Boolean aceptado);

    // Para tests
    public Mono<String> importarVariosHechos(List<DinamicaHechoInputDTO> hechosInputDTOS);
}
