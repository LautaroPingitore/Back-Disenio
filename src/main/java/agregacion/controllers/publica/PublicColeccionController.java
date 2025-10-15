package agregacion.controllers.publica;

import _exceptions.NotFoundException;
import agregacion.models.dto.input.FiltroInputDTO;
import agregacion.models.dto.input.PageInputDTO;
import agregacion.models.dto.output.ColeccionOutputDTO;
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

    @GetMapping("/{idColeccion}/hechos")
    public Mono<PageOutputDTO> getHechosColeccion(
            @PathVariable Long idColeccion,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fechaInicio,
            @RequestParam(required = false) String fechaFin,
            @RequestParam(required = false) String pais,
            @RequestParam(required = false) String cargaOrigen,
            @RequestParam(required = false) String modoNavegacion
    ) {
        PageInputDTO paginacion = new PageInputDTO(page, limit);
        FiltroInputDTO filtro = new FiltroInputDTO(categoria, fechaInicio, fechaFin, pais, cargaOrigen, modoNavegacion);

        return this.coleccionService.getAllHechosColeccion(idColeccion, paginacion, filtro);
    }

    @GetMapping
    public ResponseEntity<PageOutputDTO> getAllColecciones(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size

    ) {
        Pageable paginacion = PageRequest.of(page - 1, size);
        var col = this.coleccionService.getAllColecciones(paginacion);
        return ResponseEntity.status(200).body(col);
    }

    @GetMapping("/{idColeccion}")
    public ResponseEntity<?> getColeccionById(
            @PathVariable Long idColeccion
    ) {
        try {
            var c = this.coleccionService.getColeccionById(idColeccion);
            return ResponseEntity.status(200).body(c);
        } catch(NotFoundException n) {
            return ResponseEntity.status(404).body(n.getMessage());
        }
    }

}
