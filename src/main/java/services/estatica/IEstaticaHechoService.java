package services.estatica;

import models.dtos.output.PageOutputDTO;
import reactor.core.publisher.Mono;

public interface IEstaticaHechoService {
    // TODO: Cambiar el tipo de dato del tipo a un enum o algo más específico
    public Mono<PageOutputDTO> importHechos(String link, String tipo);
}
