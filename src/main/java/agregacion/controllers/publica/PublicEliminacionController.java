package agregacion.controllers.publica;

import _exceptions.BadRequestException;
import _exceptions.NotFoundException;
import jakarta.validation.Valid;
import agregacion.models.dto.input.SolicitudInputDTO;
import agregacion.models.dto.output.SolicitudOutputDTO;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import agregacion.services.ISolicitudesEliminacionService;


@RestController
@RequestMapping("/agre/solicitudes")
public class PublicEliminacionController {

    private ISolicitudesEliminacionService solicitudesEliminacionService;

    public PublicEliminacionController(ISolicitudesEliminacionService solicitudesEliminacionService) {
        this.solicitudesEliminacionService = solicitudesEliminacionService;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void iniciarDatosSpam() {
        this.solicitudesEliminacionService.inicializarDatosSpam();
    }

    @PostMapping("/new")
    public ResponseEntity<?> crearSolicitud(
            @Valid @RequestBody SolicitudInputDTO solicitudInputDTO
    ) {
        try {
            var s = this.solicitudesEliminacionService.create(solicitudInputDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(s);
        } catch (NotFoundException n) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(n.getMessage());
        } catch (BadRequestException b) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(b.getMessage());
        }
    }

    // Para tests
    @PostMapping("/test/spam")
    public ResponseEntity<?> verificarTextoSpam(
            @RequestBody String texto
    ) {
        try {
            var esSpam = this.solicitudesEliminacionService.esTextoSpam(texto);
            return ResponseEntity.status(HttpStatus.OK).body(esSpam);
        } catch (BadRequestException b) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(b.getMessage());
        }
    }

}
