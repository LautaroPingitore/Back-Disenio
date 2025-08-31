package dinamica.controllers.privada;

import dinamica.models.entities.Usuario;
import dinamica.services.IDinamicaUsuarioService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/din/priv/admin")
public class DinamicaUsuarioController {
    IDinamicaUsuarioService usuarioService;

    public DinamicaUsuarioController(IDinamicaUsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/health")
    public String health() {
        return "Usuario Dinamica Controller is up and running!";
    }

    @PutMapping
    public Mono<Boolean> darAdmin(@RequestBody Map<Long, Object> body) {
        Long idAdmin = (Long) body.get("idAdmin");
        Long idUsuario = (Long) body.get("idUsuario");

        return this.usuarioService.darAdmin(idAdmin, idUsuario);
    }
}
