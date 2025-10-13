package dinamica.controllers.publica;

import _exceptions.ConflictException;
import dinamica.models.dto.input.SubscriptorInputDTO;
import jakarta.validation.Valid;
import dinamica.models.dto.input.DinamicaHechoInputDTO;
import dinamica.models.dto.input.SolicitudCambioInputDTO;
import dinamica.models.dto.output.DinamicaHechoOutputDTO;
import dinamica.models.dto.output.SolicitudCambioOutputDTO;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<DinamicaHechoOutputDTO> createHecho(
            @Valid @RequestBody DinamicaHechoInputDTO hechoInputDTO
    ) {
        try {
            DinamicaHechoOutputDTO d = this.hechoService.create(hechoInputDTO);
            return ResponseEntity.ok(d);
        } catch (ConflictException ce) {
            return ResponseEntity.status(409).build();
        }
    }

    @PutMapping("/{idUsuario}/{idHecho}")
    public Mono<SolicitudCambioOutputDTO> updateHecho(
            @PathVariable Long idUsuario,
            @PathVariable Long idHecho,
            @RequestBody SolicitudCambioInputDTO solicitudCambioInputDTO
    ) {
        return this.hechoService.update(idHecho, solicitudCambioInputDTO, idUsuario);
    }
}


