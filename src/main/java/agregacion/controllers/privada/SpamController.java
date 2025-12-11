package agregacion.controllers.privada;

import agregacion.models.dto.output.SolicitudOutputDTO;
import agregacion.models.dto.output.SpamOutputDTO;
import agregacion.services.ISpamService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utils.ParseFecha;

import java.util.List;

@RestController
@RequestMapping("/agre/priv/spam")
public class SpamController {
    private ISpamService spamService;

    public SpamController(ISpamService solicitudesEliminacionService) {
        this.spamService = solicitudesEliminacionService;
    }

    @PostMapping("/{idSolicitud}/marcar")
    public Void marcarComoSpam(@PathVariable Long idSolicitud) {
         this.spamService.marcarComoSpam(idSolicitud);
            return null;
    }

    @GetMapping("/all")
    public ResponseEntity<SpamOutputDTO> getAllSpam(
            @RequestHeader(value = "Ultima-Ejecucion") String ultimaEjecucion
    ) {
        SpamOutputDTO spamList = this.spamService.getAllSpam(ParseFecha.parseFecha(ultimaEjecucion));
        return ResponseEntity.ok(spamList);
    }
}
