package dinamica.controllers.publica;

import _exceptions.BadRequestException;
import _exceptions.ConflictException;
import _exceptions.UnauthorizedException;
import dinamica.models.dto.input.LogUsuarioInputDTO;
import jakarta.validation.Valid;
import dinamica.models.dto.input.SignUsuarioInputDTO;
import dinamica.models.dto.output.UsuarioOutputDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import dinamica.services.IDinamicaUsuarioService;


@RestController
@RequestMapping("/din")
public class PublicDinamicaUsuarioController {
    private IDinamicaUsuarioService usuarioService;

    public PublicDinamicaUsuarioController(IDinamicaUsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/health")
    public String health() {
        return "Usuario Controller is up and running!";
    }

    @PostMapping("/signIn")
    public ResponseEntity<?> signIn(
            @Valid @RequestBody SignUsuarioInputDTO signUsuarioInputDTO
    ) {
        try {
            UsuarioOutputDTO u = this.usuarioService.signIn(signUsuarioInputDTO);
            return ResponseEntity.status(201).body(u);
        } catch (ConflictException c) {
            return ResponseEntity.status(409).body(c.getMessage());
        } catch (BadRequestException b) {
            return ResponseEntity.status(400).body(b.getMessage());
        }
    }

    @PostMapping("/logIn")
    public ResponseEntity<?> logIn(@Valid @RequestBody LogUsuarioInputDTO logUsuarioInputDTO
    ) {
        try {
            UsuarioOutputDTO u = this.usuarioService.logIn(logUsuarioInputDTO);
            return ResponseEntity.status(202).body(u);
        } catch (UnauthorizedException u) {
            return ResponseEntity.status(401).body(u.getMessage());
        }
    }
}
