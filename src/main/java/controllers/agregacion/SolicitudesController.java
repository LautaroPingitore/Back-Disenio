package controllers.agregacion;


import models.dtos.input.PageInputDTO;
import models.dtos.input.agregacion.SolicitudInputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.agregacion.SolicitudOutputDTO;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;
import services.agregacion.ISolicitudesEliminacionService;

@Profile("Agregacion")
@RestController
@RequestMapping("/agre/solicitudes")
public class SolicitudesController {
    private ISolicitudesEliminacionService solicitudesEliminacionService;

    public SolicitudesController(ISolicitudesEliminacionService solicitudesEliminacionService) {
        this.solicitudesEliminacionService = solicitudesEliminacionService;
    }

    @GetMapping("/health")
    public String health() {
        return "Coleccion Controller is up and running!";
    }

    @PostMapping
    public SolicitudOutputDTO crearSolicitud(
            @RequestBody SolicitudInputDTO solicitudInputDTO
    ) {
        return this.solicitudesEliminacionService.create(solicitudInputDTO);
    }

    @GetMapping
    public PageOutputDTO getAllSolicitudes(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit
    ) {
        PageInputDTO paginacion = new PageInputDTO(page, limit);
        return this.solicitudesEliminacionService.getAllSolicitudes(paginacion);
    }
}
