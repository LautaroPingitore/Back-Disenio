package agregacion.controllers.privada;


import _exceptions.BadRequestException;
import _exceptions.NotFoundException;
import _exceptions.validators.ValidEnumNombre;
import agregacion.models.dto.input.PageInputDTO;
import agregacion.models.dto.output.PageOutputDTO;
import agregacion.models.dto.output.SolicitudOutputDTO;
import agregacion.models.entities.EstadoSolicitud;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import agregacion.services.ISolicitudesEliminacionService;


@RestController
@RequestMapping("/agre/priv/solicitudes")
public class SolicitudesController {
    private ISolicitudesEliminacionService solicitudesEliminacionService;

    public SolicitudesController(ISolicitudesEliminacionService solicitudesEliminacionService) {
        this.solicitudesEliminacionService = solicitudesEliminacionService;
    }

    @GetMapping("/health")
    public String health() {
        return "Coleccion Controller is up and running!";
    }

    @GetMapping()
    public ResponseEntity<PageOutputDTO> getAllSolicitudes(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit,
            @RequestParam(required = false) EstadoSolicitud estado
    ) {
        if(page == null || page < 1) page = 1;
        if(limit == null || limit < 1) limit = 10;

        Pageable paginacion = PageRequest.of(page - 1, limit);
        var s = this.solicitudesEliminacionService.getAllSolicitudes(paginacion, estado);
        return ResponseEntity.status(HttpStatus.OK).body(s);
    }

    @GetMapping("/{idHecho}")
    public ResponseEntity<PageOutputDTO> getAllByHecho(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit,
            @PathVariable Long idHecho
    ) {
        if(page == null || page < 1) page = 1;
        if(limit == null || limit < 1) limit = 10;

        Pageable paginacion = PageRequest.of(page - 1, limit);
        var s = this.solicitudesEliminacionService.getAllByHecho(paginacion, idHecho);
        return ResponseEntity.status(HttpStatus.OK).body(s);
    }

    @PutMapping("/{idSolicitud}/{estado}") // estado: A (aceptar) R (rechazar) S (spam)
    public ResponseEntity<?> manejarSolicitud(
            @PathVariable Long idSolicitud,
            @PathVariable char estado
    ) {
        try {
            var s = this.solicitudesEliminacionService.manejarSolicitud(idSolicitud, estado);
            return ResponseEntity.status(HttpStatus.OK).body(s);
        } catch (NotFoundException n) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(n.getMessage());
        } catch (BadRequestException b) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(b.getMessage());
        }
    }
}
