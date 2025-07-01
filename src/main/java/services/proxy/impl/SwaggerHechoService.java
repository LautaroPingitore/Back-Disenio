package services.proxy.impl;

import models.dtos.input.PageInputDTO;
import models.dtos.input.proxy.SwaggerUserInputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.proxy.SwaggerHechoOutputDTO;
import models.dtos.output.proxy.response.SwaggerHechoResponseDTO;
import models.dtos.output.proxy.response.SwaggerResponse;
import models.entities.Agregacion.HechoAgregacion;
import models.entities.Commons.Categoria;
import models.entities.Commons.Coordenadas;
import models.entities.Commons.Utils.ParseFecha;
import models.entities.Proxy.HechoProxy;
import models.repositories.agregacion.IAgregacionHechoRepository;
import models.repositories.general.ICategoriaRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;
import services.proxy.ISwaggerHechoService;
import services.proxy.ISwaggerLoginService;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Profile("Proxy")
@Service
public class SwaggerHechoService implements ISwaggerHechoService {
    private WebClient webClient;
    private IAgregacionHechoRepository agregacionHechoRepository;
    private ICategoriaRepository categoriaRepository;

    public SwaggerHechoService(WebClient.Builder webClientBuilder,
                               IAgregacionHechoRepository agregacionHechoRepository,
                               ICategoriaRepository categoriaRepository
    ) {
        this.webClient = webClientBuilder.baseUrl("https://api-ddsi.disilab.ar/public").build();
        this.agregacionHechoRepository = agregacionHechoRepository;
        this.categoriaRepository = categoriaRepository;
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
    public Mono<Void> actualizarHechos(String token) {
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
                .doOnNext(hecho -> {
                    HechoProxy hechoProxy = this.convertToHechoProxy((SwaggerHechoOutputDTO) hecho);
                    var hechoExistente = agregacionHechoRepository.getById(hechoProxy.getId());
                    if(hechoExistente != null &&
                            !hechoExistente.getFechaActualizacion().equals(hechoProxy.getFechaActualizacion())) {
                        this.agregacionHechoRepository.update(
                                HechoAgregacion.fromProxy(hechoProxy),
                                hechoProxy.getId(),
                                hechoProxy.getCargaOrigen()
                        );
                    } else {
                        this.agregacionHechoRepository.save(HechoAgregacion.fromProxy(hechoProxy));
                    }
                })
                .then();

    }

    @Override
    public Mono<Void> guardarHechos(PageInputDTO p, String token) {
        return this.getAllHechos(p, token)
                .flatMap(pageOutputDTO -> {
                    List<HechoProxy> hechos = pageOutputDTO.getData().stream()
                            .map(hecho -> this.convertToHechoProxy((SwaggerHechoOutputDTO) hecho))
                            .toList();

                    hechos.forEach(h -> {
                        var existente = this.agregacionHechoRepository.getByOrigen(h.getCargaOrigen(), h.getId());
                        if(existente != null &&
                                !existente.getFechaActualizacion().equals(h.getFechaActualizacion())) {
                            this.agregacionHechoRepository.update(
                                    HechoAgregacion.fromProxy(h),
                                    h.getId(),
                                    h.getCargaOrigen()
                            );
                        } else {
                            this.agregacionHechoRepository.save(HechoAgregacion.fromProxy(h));
                        }
                    });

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
}
