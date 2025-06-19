package controllers.dinamica;

import jakarta.validation.Valid;
import models.dtos.input.dinamica.UsuarioInputDTO;
import models.dtos.output.dinamica.UsuarioOutputDTO;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import services.dinamica.IDinamicaUsuarioService;

@Profile("Dinamica")
@RestController
@RequestMapping("/din/login")
public class DinamicaLoginController {
    private IDinamicaUsuarioService usuarioService;

    public DinamicaLoginController(IDinamicaUsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/health")
    public String health() {
        return "Coleccion Controller is up and running!";
    }

    @PostMapping
    public Mono<UsuarioOutputDTO> login(@Valid @RequestBody UsuarioInputDTO usuarioInputDTO
    ) {
        return this.usuarioService.login(usuarioInputDTO);
    }
}
