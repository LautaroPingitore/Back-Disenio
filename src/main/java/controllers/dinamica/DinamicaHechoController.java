package controllers.dinamica;

import jakarta.validation.Valid;
import models.dtos.input.HechoInputDTO;
import models.dtos.input.dinamica.DinamicaHechoInputDTO;
import models.dtos.input.dinamica.SolicitudCambioInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.dtos.output.dinamica.DinamicaHechoOutputDTO;
import models.dtos.output.dinamica.SolicitudCambioOutputDTO;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import services.dinamica.IDinamicaHechoService;

import java.util.List;

@Profile("Dinamica")
@RestController
@RequestMapping("/din/hechos")
public class DinamicaHechoController {
    private IDinamicaHechoService hechoService;

    public DinamicaHechoController(IDinamicaHechoService hechoService) {
        this.hechoService = hechoService;
    }

    @GetMapping("/health")
    public String health() {
        return "Hecho Dinamica Controller is up and running!";
    }

    @PostMapping("/new")
    public Mono<DinamicaHechoOutputDTO> createHechoAnonimo(
            @Valid @RequestBody DinamicaHechoInputDTO hechoInputDTO
    ) {
        return this.hechoService.create(hechoInputDTO, null);
    }

    @PostMapping("/new/{id}")
    public Mono<DinamicaHechoOutputDTO> createHecho(
            @PathVariable(required = false) Long id,
            @Valid @RequestBody DinamicaHechoInputDTO hechoInputDTO
    ) {
        return this.hechoService.create(hechoInputDTO, id);
    }

    @PutMapping("/{idUsuario}/{idHecho}")
    public Mono<SolicitudCambioOutputDTO> updateHecho(
            @PathVariable Long idUsuario,
            @PathVariable Long idHecho,
            @RequestBody SolicitudCambioInputDTO solicitudCambioInputDTO
    ) {
        return this.hechoService.update(idHecho, solicitudCambioInputDTO, idUsuario);
    }

    @PutMapping("/{idAdmin}/{idSolicitud}/{aceptada}")
    public Mono<DinamicaHechoOutputDTO> manejarSolicitud(
            @PathVariable Long idAdmin,
            @PathVariable Long idSolicitud,
            @PathVariable Boolean aceptada
    ) {
        return this.hechoService.manejarSolicitud(idAdmin, idSolicitud, aceptada);
    }

    // Para tests
    @PostMapping("/import")
    public Mono<String> crearMuchosHechos(
            @Valid @RequestBody List<DinamicaHechoInputDTO> hechosInputDTO
    ) {
        return this.hechoService.importarVariosHechos(hechosInputDTO);
    }
}