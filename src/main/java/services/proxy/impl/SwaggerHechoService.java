package services.proxy.impl;

import models.dtos.input.PageInputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.proxy.SwaggerHechoOutputDTO;
import models.dtos.response.SwaggerHechoResponseDTO;
import models.dtos.response.SwaggerResponse;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import services.proxy.ISwaggerHechoService;

import java.util.ArrayList;

@Profile("Proxy")
@Service
public class SwaggerHechoService implements ISwaggerHechoService {
    private WebClient webClient;

    public SwaggerHechoService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("https://api-ddsi.disilab.ar/public").build();
    }

    @Override
    public Mono<PageOutputDTO> getAllHechos(PageInputDTO paginacion) {
        return webClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/desastres")
                        .queryParam("page", paginacion.getPage())
                        .queryParam("per_page", paginacion.getLimit())
                        .build())
                .retrieve()
                .onStatus(HttpStatusCode::isError, response ->
                        response.bodyToMono(SwaggerResponse.class).flatMap(errorBody ->
                                Mono.error(new RuntimeException(errorBody.getMessage()))
                        )
                )
                .bodyToMono(SwaggerHechoResponseDTO.class)
                .map(respuesta -> new PageOutputDTO(
                        paginacion.getPage(),
                        respuesta.getPer_page(),
                        respuesta.getTotal(),
                        new ArrayList<>(respuesta.getData())
                ));
    }



    @Override
    public Mono<SwaggerHechoOutputDTO> getHechoById(Long id) {
        return webClient
                .get()
                .uri("/api/desastres/{id}", id)
                .retrieve()
                .onStatus(HttpStatusCode::isError, response ->
                        response.bodyToMono(SwaggerResponse.class).flatMap(errorBody ->
                                Mono.error(new RuntimeException(errorBody.getMessage()))
                        )
                )
                .bodyToMono(SwaggerHechoOutputDTO.class);
    }
}
