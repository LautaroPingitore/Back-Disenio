package dinamica.controllers.publica;

import _exceptions.ConflictException;
import _exceptions.NotFoundException;
import dinamica.services.IDinamicaHechoService;
import dinamica.models.dto.input.SubscriptorInputDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import reactor.core.publisher.Mono;

@Controller
@RequestMapping("/din/")
public class DinamicaSubscriptorController {
    IDinamicaHechoService hechoService;

    public DinamicaSubscriptorController(IDinamicaHechoService hechoService) {
        this.hechoService = hechoService;
    }

    @PostMapping("/subscribe")
    public ResponseEntity<String> subscribe(
            @Valid @RequestBody SubscriptorInputDTO subscriptor
    ) {
        try {
            this.hechoService.suscribir(subscriptor);
            return ResponseEntity.status(201).body("Suscripción creada");
        } catch (ConflictException c) {
            return ResponseEntity.status(409).body(c.getMessage());
        }
    }

    @PostMapping("/unsubscribe")
    public ResponseEntity<String> unsubscribe(
            @NotEmpty @RequestBody String url
    ) {
        try {
            this.hechoService.desuscribir(url);
            return ResponseEntity.status(200).body("Suscripción eliminada");
        } catch (NotFoundException n) {
            return ResponseEntity.status(404).body(n.getMessage());
        }
    }
}
