package controllers.dinamica;

import jakarta.validation.Valid;
import models.dtos.input.HechoInputDTO;
import models.dtos.input.dinamica.SolicitudCambioInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.dtos.output.dinamica.SolicitudCambioOutputDTO;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import services.dinamica.IDinamicaHechoService;

@RestController
@RequestMapping("/din/hechos")
public class DinamicaHechoController {
    private IDinamicaHechoService hechoService;

    public DinamicaHechoController(IDinamicaHechoService hechoService) {
        this.hechoService = hechoService;
    }

    @GetMapping("/health")
    public String health() {
        return "Coleccion Controller is up and running!";
    }

    @PostMapping("/new/{id}")
    public Mono<HechoOutputDTO> createHecho(
            @PathVariable(required = false) Long id,
            @Valid @RequestBody HechoInputDTO hechoInputDTO
    ) {
        return this.hechoService.create(hechoInputDTO, id);
    }

    @PutMapping("/{id}/{idHecho}")
    public Mono<SolicitudCambioOutputDTO> updateHecho(
            @PathVariable Long id,
            @PathVariable Long idHecho,
            @RequestBody SolicitudCambioInputDTO solicitudCambioInputDTO
    ) {
        return this.hechoService.update(idHecho, solicitudCambioInputDTO, id);
    }
}