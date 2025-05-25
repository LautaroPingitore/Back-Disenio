package controllers.dinamica;

import models.dtos.input.UsuarioInputDTO;
import models.dtos.output.UsuarioOutputDTO;
import models.repositories.IUsuarioRepository;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import services.dinamica.IDinamicaUsuarioService;

@RestController
@RequestMapping("/din/login")
public class DinamicaLoginController {
    private IDinamicaUsuarioService usuarioService;

    public DinamicaLoginController(IDinamicaUsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PutMapping
    public Mono<UsuarioOutputDTO> login(
            @RequestParam String nombre,
            @RequestParam(required = false) String apellido,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) Integer edad
    ) {
        return this.usuarioService.login(new UsuarioInputDTO(nombre, apellido, email, edad));
    }
}
