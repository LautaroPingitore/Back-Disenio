package estatica.services;

import Z_deprecados.dto.input.PageInputDTO;
import Z_deprecados.dto.output.PageOutputDTO;
import estatica.models.entities.HechoEstatica;
import estatica.models.entities.pub_sub.PublicadorE;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IEstaticaHechoService extends PublicadorE {
    public Mono<PageOutputDTO> importHechos(String link);
    public Mono<PageOutputDTO> getAllHechos(PageInputDTO paginacion);
}
