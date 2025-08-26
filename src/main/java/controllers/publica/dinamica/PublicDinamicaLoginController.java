package controllers.publica.dinamica;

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
public class PublicDinamicaLoginController {
    private IDinamicaUsuarioService usuarioService;

    public PublicDinamicaLoginController(IDinamicaUsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/health")
    public String health() {
        return "Usuario Controller is up and running!";
    }

    @PostMapping
    public Mono<UsuarioOutputDTO> login(@Valid @RequestBody UsuarioInputDTO usuarioInputDTO
    ) {
        return this.usuarioService.signIn(usuarioInputDTO);
    }
}
