package services.dinamica;

import models.dtos.input.dinamica.DinamicaHechoInputDTO;
import models.dtos.input.dinamica.SolicitudCambioInputDTO;
import models.dtos.output.dinamica.DinamicaHechoOutputDTO;
import models.dtos.output.dinamica.SolicitudCambioOutputDTO;
import models.entities.Dinamica.HechoDinamica;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IDinamicaHechoService {
    public Mono<DinamicaHechoOutputDTO> create(DinamicaHechoInputDTO hechoInputDTO, Long idUsuario);
    public Mono<SolicitudCambioOutputDTO> update(Long idHecho, SolicitudCambioInputDTO solicitudCambioInputDTO, Long idUsuario);
    public Mono<Boolean> manejarSolicitudCambio(Long idSolicitu, boolean aceptado);
    public Mono<Void> verificacionDiariaHechos();
    public Mono<Void> actualizarEdicion(HechoDinamica hechoDinamica);
    public Mono<DinamicaHechoOutputDTO> manejarSolicitud(Long idAdmin, Long idSolicitud, Boolean aceptado);

    // Para tests
    public Mono<String> importarVariosHechos(List<DinamicaHechoInputDTO> hechosInputDTOS);
}
