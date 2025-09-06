package dinamica.controllers.publica;

import dinamica.models.dto.input.SubscriptorInputDTO;
import jakarta.validation.Valid;
import dinamica.models.dto.input.DinamicaHechoInputDTO;
import dinamica.models.dto.input.SolicitudCambioInputDTO;
import dinamica.models.dto.output.DinamicaHechoOutputDTO;
import dinamica.models.dto.output.SolicitudCambioOutputDTO;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import dinamica.services.IDinamicaHechoService;


@RestController
@RequestMapping("/din/hechos")
public class PublicHechoDinamicaController {
    private IDinamicaHechoService hechoService;

    public PublicHechoDinamicaController(IDinamicaHechoService hechoService) {
        this.hechoService = hechoService;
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

    @PostMapping("/subscribe")
    public Mono<Boolean> subscribe(
            @Valid @RequestBody SubscriptorInputDTO subscriptor
    ) {
        return this.hechoService.suscribir(subscriptor.getUrl(), subscriptor.getToken());
    }

    @PostMapping("/unsubscribe")
    public Mono<Boolean> unsubscribe(
            @NotEmpty @RequestBody String url
    ) {
        return this.hechoService.desuscribir(url);
    }
}


