package services.impl;

import models.dtos.input.SwaggerUserInputDTO;
import models.dtos.response.SwaggerLoginResponse;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class SwaggerLoginService {
    private WebClient webClient;

    public SwaggerLoginService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("https://api-ddsi.disilab.ar/public").build();
    }

    public Mono<SwaggerLoginResponse> login(SwaggerUserInputDTO loginInputDTO) {
        return this.webClient.post()
                .uri("api/login")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(loginInputDTO)
                .retrieve()
                .bodyToMono(SwaggerLoginResponse.class);
    }
}