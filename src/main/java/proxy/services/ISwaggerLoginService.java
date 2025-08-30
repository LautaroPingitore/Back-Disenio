package proxy.services;

import proxy.models.dto.input.SwaggerUserInputDTO;
import proxy.models.dto.output.response.SwaggerResponse;
import reactor.core.publisher.Mono;

public interface ISwaggerLoginService {
    public Mono<SwaggerResponse> login(SwaggerUserInputDTO loginInputDTO);
}
