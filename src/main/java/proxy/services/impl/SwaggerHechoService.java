package proxy.services.impl;

import dinamica.services.impl.DinamicaHechoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import proxy.models.dto.input.PPageInputDTO;
import proxy.models.dto.output.PPageOutputDTO;
import proxy.models.dto.output.SwaggerHechoOutputDTO;
import proxy.models.dto.output.response.SwaggerHechoResponseDTO;
import proxy.models.dto.output.response.SwaggerResponse;
import proxy.models.entities.CoordenadasP;
import proxy.models.entities.HechoProxy;
import proxy.models.entities.Notificador;
import proxy.services.ISwaggerHechoService;
import reactor.core.publisher.Mono;
import utils.ParseFecha;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Service
public class SwaggerHechoService implements ISwaggerHechoService {
    private WebClient webClient;
    private static final Logger logger = LoggerFactory.getLogger(SwaggerHechoService.class);

    public SwaggerHechoService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("https://api-ddsi.disilab.ar/public").build();
    }

    @Override
    public Mono<PPageOutputDTO> getAllHechos(PPageInputDTO paginacion, String token) {
        return webClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/desastres")
                        .queryParam("page", paginacion.getPage())
                        .queryParam("per_page", paginacion.getLimit())
                        .build()
                )
                .header("Authorization", "Bearer " + token)
                .retrieve()
                .bodyToMono(SwaggerHechoResponseDTO.class)
                .map(respuesta -> new PPageOutputDTO(
                        paginacion.getPage(),
                        respuesta.getPer_page(),
                        respuesta.getTotal(),
                        new ArrayList<>(respuesta.getData())
                ));
    }

    @Override
    public Mono<SwaggerHechoOutputDTO> getHechoById(Long id, String token) {
        return webClient
                .get()
                .uri("/api/desastres/{id}", id)
                .header("Authorization", "Bearer " + token)
                .retrieve()
                .onStatus(HttpStatusCode::isError, response ->
                        response.bodyToMono(SwaggerResponse.class).flatMap(errorBody ->
                                Mono.error(new RuntimeException(errorBody.getMessage()))
                        )
                )
                .bodyToMono(SwaggerHechoOutputDTO.class);
    }

    @Override
    public Mono<Void> actualizarHechos(String token, String f, Notificador n) {
        Date fechaFiltro = ParseFecha.parseFecha(f);
        int LIMITE = 100;

        PPageInputDTO primeraPagina = new PPageInputDTO(1, LIMITE);

        return this.getAllHechos(primeraPagina, token)
                .expand(page -> {
                    int paginaActual = page.getPage();
                    int total = page.getTotal();
                    int cantidadRecibida = paginaActual * LIMITE;

                    if (cantidadRecibida >= total) {
                        return Mono.empty();
                    }

                    PPageInputDTO siguientePagina = new PPageInputDTO(paginaActual + 1, LIMITE);
                    return this.getAllHechos(siguientePagina, token);
                })
                .flatMapIterable(PPageOutputDTO::getData)
                .map(hecho -> this.convertToHechoProxy((SwaggerHechoOutputDTO) hecho))
                .filter(hechoProxy -> hechoProxy.getFechaActualizacion().after(fechaFiltro))
                .collectList()
                .flatMap(hechosActualizados -> this.enviarHechosAgregacion(hechosActualizados, n));
    }

    @Override
    public Mono<Void> guardarHechos(PPageInputDTO p, String token, Notificador n) {
        return this.getAllHechos(p, token)
                .flatMap(pageOutputDTO -> {
                    List<HechoProxy> hechos = pageOutputDTO.getData().stream()
                            .map(hecho -> this.convertToHechoProxy((SwaggerHechoOutputDTO) hecho))
                            .toList();

                    this.enviarHechosAgregacion(hechos, n);

                    return Mono.empty();
                });
    }

    private HechoProxy convertToHechoProxy(SwaggerHechoOutputDTO swaggerHecho) {
        HechoProxy hecho = new HechoProxy();
        hecho.setId(swaggerHecho.getId());
        hecho.setTitulo(swaggerHecho.getTitulo());
        hecho.setDescripcion(swaggerHecho.getDescripcion());
        hecho.setCategoria(swaggerHecho.getCategoria());

        var coordenadas = new CoordenadasP(swaggerHecho.getLatitud(), swaggerHecho.getLongitud());
        hecho.setCoordenadas(coordenadas);

        hecho.setFechaHecho(swaggerHecho.getFecha_hecho());
        hecho.setFechaCarga(swaggerHecho.getCreated_at());
        hecho.setFechaActualizacion(swaggerHecho.getUpdated_at());
        return hecho;
    }

    private Mono<Void> enviarHechosAgregacion(List<HechoProxy> hechos, Notificador n) {
        WebClient webClient = WebClient.create(n.getUrl());
        
        return webClient
                .post()
                .header(n.getHeader(), n.getToken())
                .body(Mono.just(hechos), HechoProxy.class)
                .retrieve()
                .bodyToMono(Void.class)
                .doOnError(error -> logger.error("Error notificando al subscriptor {}: {}", n.getUrl(), error.getMessage()))
                .then();
    }
}
