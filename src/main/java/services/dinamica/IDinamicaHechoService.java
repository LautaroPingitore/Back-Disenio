package services.dinamica;

import models.dtos.input.HechoInputDTO;
import models.dtos.output.HechoOutputDTO;
import reactor.core.publisher.Mono;

public interface IDinamicaHechoService {
    public Mono<HechoOutputDTO> create(HechoInputDTO hechoInputDTO, Long idUsuario);
    public Mono<HechoOutputDTO> update(Long idHecho, HechoInputDTO hechoInputDTO, Long idUsuario);
    public Mono<Void> verificacionDiariaHechos();
}
