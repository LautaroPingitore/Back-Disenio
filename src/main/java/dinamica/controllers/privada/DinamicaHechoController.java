package dinamica.controllers.privada;

import _exceptions.BadRequestException;
import _exceptions.ConflictException;
import _exceptions.NotFoundException;
import _exceptions.UnauthorizedException;
import _exceptions.validators.ValidEnumNombre;
import dinamica.models.entities.EstadoSolicitud;
import jakarta.validation.Valid;
import dinamica.models.dto.input.DinamicaHechoInputDTO;
import dinamica.models.dto.output.DinamicaHechoOutputDTO;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import dinamica.services.IDinamicaHechoService;

import java.util.List;


@RestController
@RequestMapping("/din/priv/hechos")
public class DinamicaHechoController {
    private IDinamicaHechoService hechoService;

    public DinamicaHechoController(IDinamicaHechoService hechoService) {
        this.hechoService = hechoService;
    }

    @GetMapping("/health")
    public String health() {
        return "Hecho Dinamica Controller is up and running!";
    }

    @GetMapping("/solicitudes")
    public ResponseEntity<?> obtenerSolicitudes(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit,
            @RequestParam(required = false) EstadoSolicitud estado
    ) {
        if(page == null || page < 1) page = 1;
        if(limit == null || limit < 1) limit = 10;

        Pageable paginacion = PageRequest.of(page - 1, limit);

        var p = this.hechoService.getAllSolicitudes(paginacion, estado);
        return ResponseEntity.status(200).body(p);
    }

    @PutMapping("/solicitudCambio/{idSolicitud}")
    public ResponseEntity<?> manejarSolicitud(
            @PathVariable Long idSolicitud,
            @RequestParam Long idAdmin,
            @RequestParam Boolean aceptada
    ) {
        try {
            DinamicaHechoOutputDTO d = this.hechoService.manejarSolicitud(idAdmin, idSolicitud, aceptada);
            return ResponseEntity.status(202).body(d);
        } catch (UnauthorizedException u) {
            return ResponseEntity.status(401).body(u.getMessage());
        } catch (NotFoundException n) {
            return ResponseEntity.status(404).body(n.getMessage());
        } catch (BadRequestException b) {
            return ResponseEntity.status(400).body(b.getMessage());
        }
    }

    // Para tests
    @PostMapping("/import")
    public ResponseEntity<String> crearMuchosHechos(
            @Valid @RequestBody List<DinamicaHechoInputDTO> hechosInputDTO
    ) {
        try {
            String s = this.hechoService.importarVariosHechos(hechosInputDTO);
            return ResponseEntity.status(200).body(s);
        } catch (ConflictException c) {
            return ResponseEntity.status(409).body(c.getMessage());
        } catch (NotFoundException n) {
            return ResponseEntity.status(404).body(n.getMessage());
        }
    }
}