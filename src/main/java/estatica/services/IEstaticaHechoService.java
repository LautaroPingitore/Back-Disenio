package estatica.services;

import Z_deprecados.dto.input.PageInputDTO;
import Z_deprecados.dto.output.PageOutputDTO;
import estatica.models.entities.HechoEstatica;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IEstaticaHechoService {
    public Mono<PageOutputDTO> importHechos(String link);
    public Mono<PageOutputDTO> getAllHechos(PageInputDTO paginacion);
    Mono<Boolean> enviarHechos(List<HechoEstatica> hechos);
}
