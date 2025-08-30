package dinamica.controllers.publica;

import jakarta.validation.Valid;
import dinamica.models.dto.input.SignUsuarioInputDTO;
import dinamica.models.dto.output.UsuarioOutputDTO;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import dinamica.services.IDinamicaUsuarioService;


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
    public Mono<UsuarioOutputDTO> login(@Valid @RequestBody SignUsuarioInputDTO signUsuarioInputDTO
    ) {
        return this.usuarioService.signIn(signUsuarioInputDTO);
    }
}
