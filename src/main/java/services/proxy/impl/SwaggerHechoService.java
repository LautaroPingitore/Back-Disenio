package services.proxy.impl;

import models.dtos.input.PageInputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.SwaggerHechoOutputDTO;
import models.dtos.response.SwaggerHechoResponseDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import services.proxy.ISwaggerHechoService;

import java.util.ArrayList;

@Service
public class SwaggerHechoService implements ISwaggerHechoService {
    private WebClient webClient;

    public SwaggerHechoService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("https://api-ddsi.disilab.ar/public").build();
    }

    @Override
    public Mono<PageOutputDTO> getAllHechos(PageInputDTO paginacion) {
        String uri = "?page=" + paginacion.getPage() + "&per_page=" + paginacion.getLimit();

        Mono<SwaggerHechoResponseDTO> respuesta =
                webClient
                .get()
                .uri(uri)
                .retrieve()
                .bodyToMono(SwaggerHechoResponseDTO.class);

        PageOutputDTO data = new PageOutputDTO(
                paginacion.getPage(),
                respuesta.block().getPer_page(),
                respuesta.block().getTotal(),
                new ArrayList<>(respuesta.block().getData())
        );

        return Mono.just(data);
    }

    @Override
    public Mono<SwaggerHechoOutputDTO> getHechoById(Long id) {
        return webClient
                .get()
                .uri("api/desastres/{id}", id)
                .retrieve()
                .bodyToMono(SwaggerHechoOutputDTO.class);
    }
}
