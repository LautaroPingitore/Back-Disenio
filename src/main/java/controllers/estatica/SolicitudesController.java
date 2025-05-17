package controllers.estatica;


import models.dtos.input.PageInputDTO;
import models.dtos.input.SolicitudInputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.SolicitudOutputDTO;
import org.springframework.web.bind.annotation.*;
import services.estatica.ISolicitudesEliminacionService;
import services.estatica.impl.SolicitudesEliminacionService;


@RestController
@RequestMapping("/solicitudes")
public class SolicitudesController {
    private ISolicitudesEliminacionService solicitudesEliminacionService;

    public SolicitudesController(SolicitudesEliminacionService solicitudesEliminacionService) {
        this.solicitudesEliminacionService = solicitudesEliminacionService;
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
