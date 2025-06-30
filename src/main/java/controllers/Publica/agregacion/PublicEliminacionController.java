package controllers.Publica.agregacion;

import jakarta.validation.Valid;
import models.dtos.input.agregacion.SolicitudInputDTO;
import models.dtos.output.agregacion.SolicitudOutputDTO;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import services.agregacion.ISolicitudesEliminacionService;

@Profile("Agregacion")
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
