package services.estatica;

import models.dtos.input.PageInputDTO;
import models.dtos.output.PageOutputDTO;
import reactor.core.publisher.Mono;

public interface IEstaticaHechoService {
    public Mono<PageOutputDTO> importHechos(String link);
    public Mono<PageOutputDTO> getAllHechos(PageInputDTO paginacion);

}
