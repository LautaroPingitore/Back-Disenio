package proxy.services;

import Z_deprecados.dto.input.PageInputDTO;
import Z_deprecados.dto.output.PageOutputDTO;
import proxy.models.dto.output.SwaggerHechoOutputDTO;
import reactor.core.publisher.Mono;

public interface ISwaggerHechoService {
    public Mono<PageOutputDTO> getAllHechos(PageInputDTO p, String token);
    public Mono<SwaggerHechoOutputDTO> getHechoById(Long id, String token);
    public Mono<Void> actualizarHechos(String token, String fechaFiltro);

    public Mono<Void> guardarHechos(PageInputDTO p, String token);
}
