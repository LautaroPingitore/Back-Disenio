package agregacion.controllers.privada;

import agregacion.models.dto.output.SolicitudOutputDTO;
import agregacion.services.ISpamService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
