package dinamica.controllers.publica;

import dinamica.models.dto.input.LogUsuarioInputDTO;
import jakarta.validation.Valid;
import dinamica.models.dto.input.SignUsuarioInputDTO;
import dinamica.models.dto.output.UsuarioOutputDTO;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import dinamica.services.IDinamicaUsuarioService;


@RestController
@RequestMapping("/din/usuario/")
public class PublicDinamicaUsuarioController {
    private IDinamicaUsuarioService usuarioService;

    public PublicDinamicaUsuarioController(IDinamicaUsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/health")
    public String health() {
        return "Usuario Controller is up and running!";
    }

    @PostMapping("signIn")
    public Mono<UsuarioOutputDTO> signIn(@Valid @RequestBody SignUsuarioInputDTO signUsuarioInputDTO
    ) {
        return this.usuarioService.signIn(signUsuarioInputDTO);
    }

    @PostMapping("logIn")
    public Mono<UsuarioOutputDTO> logIn(@Valid @RequestBody LogUsuarioInputDTO logUsuarioInputDTO
    ) {
        return this.usuarioService.logIn(logUsuarioInputDTO);
    }
}
