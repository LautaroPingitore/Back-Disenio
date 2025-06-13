package services.proxy;

import models.dtos.input.proxy.SwaggerUserInputDTO;
import models.dtos.response.SwaggerResponse;
import reactor.core.publisher.Mono;

public interface ISwaggerLoginService {
    public Mono<SwaggerResponse> login(SwaggerUserInputDTO loginInputDTO);
}
