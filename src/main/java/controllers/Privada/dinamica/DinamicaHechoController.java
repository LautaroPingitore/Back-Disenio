package controllers.Privada.dinamica;

import jakarta.validation.Valid;
import models.dtos.input.dinamica.DinamicaHechoInputDTO;
import models.dtos.output.dinamica.DinamicaHechoOutputDTO;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import services.dinamica.IDinamicaHechoService;

import java.util.List;

@Profile("Dinamica")
@RestController
@RequestMapping("/priv/din/hechos")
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