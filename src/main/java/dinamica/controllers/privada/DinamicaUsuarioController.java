package dinamica.controllers.privada;

import _exceptions.NotFoundException;
import _exceptions.UnauthorizedException;
import dinamica.models.dto.input.DarAdminDTO;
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
    public ResponseEntity<String> darAdmin(@RequestBody DarAdminDTO dto) {
        try {
            this.usuarioService.darAdmin(dto.getIdAdmin(), dto.getIdUsuario());
            return ResponseEntity.status(200).body("El usuario con id " + dto.getIdUsuario() + " ha sido promovido a admin por el usuario con id " + dto.getIdAdmin());
        } catch (UnauthorizedException u) {
            return ResponseEntity.status(401).body(u.getMessage());
        } catch (NotFoundException n) {
            return ResponseEntity.status(404).body(n.getMessage());
        }
    }
}
