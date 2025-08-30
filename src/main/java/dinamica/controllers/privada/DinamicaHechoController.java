package dinamica.controllers.privada;

import jakarta.validation.Valid;
import dinamica.models.dto.input.DinamicaHechoInputDTO;
import dinamica.models.dto.output.DinamicaHechoOutputDTO;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import dinamica.services.IDinamicaHechoService;

import java.util.List;


@RestController
@RequestMapping("/din/priv/hechos")
public class DinamicaHechoController {
    private IDinamicaHechoService hechoService;

    public DinamicaHechoController(IDinamicaHechoService hechoService) {
        this.hechoService = hechoService;
    }

    @GetMapping("/health")
    public String health() {
        return "Hecho Dinamica Controller is up and running!";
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