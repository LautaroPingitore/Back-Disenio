package agregacion.controllers.privada;

import agregacion.models.dto.input.PageInputDTO;
import agregacion.models.dto.output.PageOutputDTO;
import jakarta.validation.Valid;
import agregacion.models.dto.input.ColeccionInputDTO;
import agregacion.models.dto.input.UpdateColeccionInputDTO;
import agregacion.models.dto.output.ColeccionOutputDTO;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import agregacion.services.IColeccionService;


@RestController
@RequestMapping("/agre/priv/colecciones")
public class ColeccionController {

    private IColeccionService coleccionService;

    public ColeccionController(IColeccionService coleccionService) {
        this.coleccionService = coleccionService;
    }

    @GetMapping("/health")
    public String health() {
        return "Coleccion Controller is up and running!";
    }

    @PostMapping("/new")
    public Mono<ColeccionOutputDTO> craeteColeccion(
            @Valid @RequestBody ColeccionInputDTO coleccionInputDTO
    ) {
        return this.coleccionService.create(coleccionInputDTO);
    }

    @GetMapping("/{idColeccion}")
    public Mono<ColeccionOutputDTO> getColeccionById(
            @PathVariable Long idColeccion
    ) {
        return this.coleccionService.getColeccionById(idColeccion);
    }

    @GetMapping
    public Mono<PageOutputDTO> getAllColecciones(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit

    ) {
        PageInputDTO paginacion = new PageInputDTO(page, limit);
        return this.coleccionService.getAllColecciones(paginacion);
    }

    @PutMapping("/{idColeccion}")
    public Mono<ColeccionOutputDTO> updateColeccion(
            @PathVariable Long idColeccion,
            @Valid @RequestBody UpdateColeccionInputDTO coleccionInputDTO
    ) {
        return this.coleccionService.update(idColeccion, coleccionInputDTO);
    }

    @DeleteMapping("/{idColeccion}")
    public Mono<Void> deleteColeccion(
            @PathVariable Long idColeccion
    ) {
        return this.coleccionService.deleteById(idColeccion);
    }

    // Para tests
    @GetMapping("/hechosTotales")
    public Mono<PageOutputDTO> getHechosTotales(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit
    ) {
        PageInputDTO paginacion = new PageInputDTO(page, limit);

        return this.coleccionService.getHechosTotales(paginacion);
    }

}
