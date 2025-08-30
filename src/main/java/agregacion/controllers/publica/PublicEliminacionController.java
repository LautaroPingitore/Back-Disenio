package agregacion.controllers.publica;

import jakarta.validation.Valid;
import agregacion.models.dto.input.SolicitudInputDTO;
import agregacion.models.dto.output.SolicitudOutputDTO;
import org.springframework.context.annotation.Profile;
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

    @PostMapping
    public SolicitudOutputDTO crearSolicitud(
            @Valid @RequestBody SolicitudInputDTO solicitudInputDTO
    ) {
        return this.solicitudesEliminacionService.create(solicitudInputDTO);
    }
}
