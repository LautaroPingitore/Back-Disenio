package controllers.agregacion;


import models.dtos.input.PageInputDTO;
import models.dtos.input.SolicitudInputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.SolicitudOutputDTO;
import org.springframework.web.bind.annotation.*;
import services.agregacion.ISolicitudesEliminacionService;
import services.agregacion.impl.SolicitudesEliminacionService;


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
