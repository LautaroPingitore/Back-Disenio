package estatica.services;

import Z_deprecados.dto.input.PageInputDTO;
import Z_deprecados.dto.output.PageOutputDTO;
import reactor.core.publisher.Mono;

public interface IEstaticaHechoService {
    public Mono<PageOutputDTO> importHechos(String link);
    public Mono<PageOutputDTO> getAllHechos(PageInputDTO paginacion);

}
