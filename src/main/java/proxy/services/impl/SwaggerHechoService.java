package proxy.services.impl;

import Z_deprecados.dto.input.PageInputDTO;
import Z_deprecados.dto.output.PageOutputDTO;
import proxy.models.dto.output.SwaggerHechoOutputDTO;
import proxy.models.dto.output.response.SwaggerHechoResponseDTO;
import proxy.models.dto.output.response.SwaggerResponse;
import Z_deprecados.entities.Categoria;
import Z_deprecados.entities.Coordenadas;
import proxy.models.entities.HechoProxy;
import Z_deprecados.repositories.ICategoriaRepository;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import proxy.services.ISwaggerHechoService;
import utils.ParseFecha;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Service
public class SwaggerHechoService implements ISwaggerHechoService {
    private WebClient webClient;
    private ICategoriaRepository categoriaRepository;
    private WebClient webClientAgregacion;

    public SwaggerHechoService(WebClient.Builder webClientBuilder,
                               ICategoriaRepository categoriaRepository,
                                 WebClient.Builder webClientAgregacionBuilder
    ) {
        this.webClient = webClientBuilder.baseUrl("https://api-ddsi.disilab.ar/public").build();
        this.categoriaRepository = categoriaRepository;
        this.webClientAgregacion = webClientBuilder.baseUrl("https://api-ddsi.disilab.ar/agre/priv").build();
    }

    @Override
    public Mono<PageOutputDTO> getAllHechos(PageInputDTO paginacion, String token) {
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
                .map(respuesta -> new PageOutputDTO(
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
    public Mono<Void> actualizarHechos(String token, String f) {
        Date fechaFiltro = ParseFecha.parseFecha(f);
        int LIMITE = 100;

        PageInputDTO primeraPagina = new PageInputDTO(1, LIMITE);

        return this.getAllHechos(primeraPagina, token)
                .expand(page -> {
                    int paginaActual = page.getPage();
                    int total = page.getTotal();
                    int cantidadRecibida = paginaActual * LIMITE;

                    if (cantidadRecibida >= total) {
                        return Mono.empty();
                    }

                    PageInputDTO siguientePagina = new PageInputDTO(paginaActual + 1, LIMITE);
                    return this.getAllHechos(siguientePagina, token);
                })
                .flatMapIterable(PageOutputDTO::getData)
                .map(hecho -> this.convertToHechoProxy((SwaggerHechoOutputDTO) hecho))
                .filter(hechoProxy -> hechoProxy.getFechaActualizacion().after(fechaFiltro))
                .collectList()
                .flatMap(this::enviarHechosAgregacion);
    }

    @Override
    public Mono<Void> guardarHechos(PageInputDTO p, String token) {
        return this.getAllHechos(p, token)
                .flatMap(pageOutputDTO -> {
                    List<HechoProxy> hechos = pageOutputDTO.getData().stream()
                            .map(hecho -> this.convertToHechoProxy((SwaggerHechoOutputDTO) hecho))
                            .toList();

                    this.enviarHechosAgregacion(hechos);

                    return Mono.empty();
                });
    }

    private HechoProxy convertToHechoProxy(SwaggerHechoOutputDTO swaggerHecho) {
        HechoProxy hecho = new HechoProxy();
        hecho.setId(swaggerHecho.getId());
        hecho.setTitulo(swaggerHecho.getTitulo());
        hecho.setDescripcion(swaggerHecho.getDescripcion());

        var categoria = this.categoriaRepository.getByName(swaggerHecho.getCategoria());
        if(categoria == null) {
            categoria = this.categoriaRepository.save(new Categoria(swaggerHecho.getCategoria()));
        }
        hecho.setCategoria(categoria);

        var coordenadas = new Coordenadas(swaggerHecho.getLatitud(), swaggerHecho.getLongitud());
        hecho.setCoordenadas(coordenadas);

        hecho.setFechaHecho(swaggerHecho.getFecha_hecho());
        hecho.setFechaCarga(swaggerHecho.getCreated_at());
        hecho.setFechaActualizacion(swaggerHecho.getUpdated_at());
        return hecho;
    }

    private Mono<Void> enviarHechosAgregacion(List<HechoProxy> hechos) {
        return webClientAgregacion
                .post()
                .uri("/hechos/proxy")
                .header("X-ADMIN-TOKEN", "GRUPO-28")
                .bodyValue(hechos)
                .retrieve()
                .bodyToMono(Void.class);
    }
}
