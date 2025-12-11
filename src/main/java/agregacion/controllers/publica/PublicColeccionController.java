package agregacion.controllers.publica;

import _exceptions.NotFoundException;
import agregacion.models.dto.input.FiltroInputDTO;
import agregacion.models.dto.input.PageInputDTO;
import agregacion.models.dto.output.PageOutputDTO;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import agregacion.services.IColeccionService;

import org.springframework.data.domain.Pageable;


@RestController
@RequestMapping("/agre/colecciones")
public class PublicColeccionController {

    private IColeccionService coleccionService;

    public PublicColeccionController(IColeccionService coleccionService) {
        this.coleccionService = coleccionService;
    }

    @GetMapping
    public ResponseEntity<PageOutputDTO> getAllColecciones(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit

    ) {
        if(page == null || page < 1) page = 1;
        if(limit == null || limit < 1) limit = 10;

        Pageable paginacion = PageRequest.of(page - 1, limit);
        var col = this.coleccionService.getAllColecciones(paginacion);
        return ResponseEntity.status(200).body(col);
    }

    @GetMapping("/destacadas")
    public ResponseEntity<PageOutputDTO> getColeccionesDestacadas(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit

    ) {
        if(page == null || page < 1) page = 1;
        if(limit == null || limit < 1) limit = 10;

        Pageable paginacion = PageRequest.of(page - 1, limit);
        var col = this.coleccionService.getColeccionesDestacadas(paginacion);
        return ResponseEntity.status(200).body(col);
    }

    @GetMapping("/{idColeccion}")
    public ResponseEntity<?> getColeccionById(
            @PathVariable String idColeccion
    ) {
        try {
            var c = this.coleccionService.getColeccionById(idColeccion);
            return ResponseEntity.status(200).body(c);
        } catch(NotFoundException n) {
            return ResponseEntity.status(404).body(n.getMessage());
        }
    }

}
