package services.proxy;

import models.dtos.input.proxy.SwaggerUserInputDTO;
import models.dtos.output.proxy.response.SwaggerResponse;
import reactor.core.publisher.Mono;

public interface ISwaggerLoginService {
    public Mono<SwaggerResponse> login(SwaggerUserInputDTO loginInputDTO);
}
