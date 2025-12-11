package proxy.controllers;

import _exceptions.validators.FormatoFecha;
import org.springframework.http.ResponseEntity;
import proxy.models.dto.input.PPageInputDTO;
import proxy.models.dto.output.PPageOutputDTO;
import proxy.models.dto.output.SwaggerHechoOutputDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import proxy.models.entities.Notificador;
import reactor.core.publisher.Mono;
import proxy.services.ISwaggerHechoService;


@RestController
@RequestMapping("/api/priv/desastres")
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
    public Mono<PPageOutputDTO> getAllHechos(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer limit,
            @RequestHeader("Authorization") String token
    ) {
        PPageInputDTO paginacion = new PPageInputDTO(page, limit);
        return swaggerHechoService.getAllHechos(paginacion, this.extractToken(token));
    }

    @GetMapping("/{id}")
    public Mono<SwaggerHechoOutputDTO> getHechoById(
            @PathVariable Long id,
            @RequestHeader("Authorization") String token
    ) {
        return this.swaggerHechoService.getHechoById(id, this.extractToken(token));
    }

    @GetMapping("/actualizarHechos")
    public Mono<Void> actualizarHechos(
            @RequestParam @FormatoFecha String ultimaActualizacion,
            @RequestHeader("Authorization") String token,
            @RequestHeader("URL") String url,
            @RequestHeader("TOKEN") String tokenApi,
            @RequestHeader("HEADER") String header
    ) {
        return swaggerHechoService.actualizarHechos(ultimaActualizacion, this.extractToken(token), new Notificador(url, tokenApi, header));
    }

    @GetMapping("/guardarHechos")
    public ResponseEntity guardarHecho(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer limit,
            @RequestHeader("Authorization") String token,
            @RequestHeader("URL") String url,
            @RequestHeader("TOKEN") String tokenApi,
            @RequestHeader("HEADER") String header
    ) {
        PPageInputDTO paginacion = new PPageInputDTO(page, limit);
        swaggerHechoService.guardarHechos(paginacion, this.extractToken(token), new Notificador(url, tokenApi, header));
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Proceso de guardado iniciado");
    }


    private String extractToken(String authHeader) {
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }
        throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Token de autorización no válido");
    }
}