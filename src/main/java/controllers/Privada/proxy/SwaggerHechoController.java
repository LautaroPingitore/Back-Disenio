package controllers.Privada.proxy;

import models.dtos.input.PageInputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.proxy.SwaggerHechoOutputDTO;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;
import services.proxy.ISwaggerHechoService;

@Profile("Proxy")
@RestController
@RequestMapping("/priv/api/desastres")
public class SwaggerHechoController {
    private final ISwaggerHechoService swaggerHechoService;

    public SwaggerHechoController(ISwaggerHechoService swaggerHechoService) {
        this.swaggerHechoService = swaggerHechoService;
    }

    @GetMapping("/health")
    public String health() {
        return "Coleccion Controller is up and running!";
    }

    @GetMapping
    public Mono<PageOutputDTO> getAllHechos(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer limit,
            @RequestHeader("Authorization") String token
    ) {
        PageInputDTO paginacion = new PageInputDTO(page, limit);
        return swaggerHechoService.getAllHechos(paginacion, this.extractToken(token));
    }

    @GetMapping("/{id}")
    public Mono<SwaggerHechoOutputDTO> getHechoById(
            @PathVariable Long id,
            @RequestHeader("Authorization") String token
    ) {
        return this.swaggerHechoService.getHechoById(id, this.extractToken(token));
    }

    @GetMapping("/guardarHechos")
    public Mono<Void> guardarHecho(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer limit,
            @RequestHeader("Authorization") String token
    ) {
        PageInputDTO paginacion = new PageInputDTO(page, limit);
        return swaggerHechoService.guardarHechos(paginacion, this.extractToken(token));
    }


    private String extractToken(String authHeader) {
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }
        throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Token de autorización no válido");
    }
}