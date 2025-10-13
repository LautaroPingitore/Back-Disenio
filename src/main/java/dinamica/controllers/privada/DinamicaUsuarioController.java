package dinamica.controllers.privada;

import _exceptions.NotFoundException;
import _exceptions.UnauthorizedException;
import dinamica.models.entities.Usuario;
import dinamica.services.IDinamicaUsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<?> darAdmin(@RequestBody Map<Long, Object> body) {
        Long idAdmin = (Long) body.get("idAdmin");
        Long idUsuario = (Long) body.get("idUsuario");

        if(idAdmin == null || idUsuario == null) {
            return ResponseEntity.status(400).body("Faltan datos obligatorios");
        }

        try {
            this.usuarioService.darAdmin(idAdmin, idUsuario);
            return ResponseEntity.status(200).build();
        } catch (UnauthorizedException u) {
            return ResponseEntity.status(401).body(u.getMessage());
        } catch (NotFoundException n) {
            return ResponseEntity.status(404).body(n.getMessage());
        }
    }
}
