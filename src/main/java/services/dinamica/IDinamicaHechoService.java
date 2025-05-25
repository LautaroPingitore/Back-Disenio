package services.dinamica;

import models.dtos.input.HechoInputDTO;
import models.dtos.input.SolicitudCambioInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.dtos.output.SolicitudCambioOutputDTO;
import reactor.core.publisher.Mono;

public interface IDinamicaHechoService {
    public Mono<HechoOutputDTO> create(HechoInputDTO hechoInputDTO, Long idUsuario);
    public Mono<SolicitudCambioOutputDTO> update(Long idHecho, SolicitudCambioInputDTO solicitudCambioInputDTO, Long idUsuario);
    public Mono<Boolean> manejarSolicitudCambio(Long idSolicitu, boolean aceptado);
    public Mono<Void> verificacionDiariaHechos();
}
