package proxy.services.impl;

import proxy.models.dto.input.SwaggerUserInputDTO;
import proxy.models.dto.output.response.SwaggerResponse;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import proxy.services.ISwaggerLoginService;


@Service
public class SwaggerLoginService implements ISwaggerLoginService {
    private WebClient webClient;

    public SwaggerLoginService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("https://api-ddsi.disilab.ar/public").build();
    }

    @Override
    public Mono<SwaggerResponse> login(SwaggerUserInputDTO loginInputDTO) {
        return this.webClient
                .post()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/login")
                        .build()
                )
                .bodyValue(loginInputDTO)
                .retrieve()
                .bodyToMono(SwaggerResponse.class);
    }
}