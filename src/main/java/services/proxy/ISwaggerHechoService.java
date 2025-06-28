package services.proxy;

import models.dtos.input.PageInputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.proxy.SwaggerHechoOutputDTO;
import reactor.core.publisher.Mono;

public interface ISwaggerHechoService {
    public Mono<PageOutputDTO> getAllHechos(PageInputDTO p, String token);
    public Mono<SwaggerHechoOutputDTO> getHechoById(Long id, String token);
    public Mono<Void> actualizarHechos(String token);

    public Mono<Void> guardarHechos(PageInputDTO p, String token);
}
