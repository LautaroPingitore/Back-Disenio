package services.proxy;

import models.dtos.input.SwaggerUserInputDTO;
import models.dtos.response.SwaggerLoginResponse;
import reactor.core.publisher.Mono;

public interface ISwaggerLoginService {
    public Mono<SwaggerLoginResponse> login(SwaggerUserInputDTO loginInputDTO);
}
