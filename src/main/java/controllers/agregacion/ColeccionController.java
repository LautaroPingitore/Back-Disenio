package controllers.agregacion;

import jakarta.validation.Valid;
import models.dtos.input.agregacion.ColeccionInputDTO;
import models.dtos.input.agregacion.UpdateColeccionInputDTO;
import models.dtos.output.agregacion.ColeccionOutputDTO;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import models.dtos.input.agregacion.FiltroInputDTO;
import models.dtos.input.PageInputDTO;
import models.dtos.output.PageOutputDTO;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import services.agregacion.IColeccionService;

@Profile("Agregacion")
@RestController
@RequestMapping("/agre/colecciones")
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
            @PathVariable String idColeccion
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
            @PathVariable String idColeccion,
            @Valid @RequestBody UpdateColeccionInputDTO coleccionInputDTO
    ) {
        return this.coleccionService.update(idColeccion, coleccionInputDTO);
    }

    @DeleteMapping("/{idColeccion}")
    public Mono<Void> deleteColeccion(
            @PathVariable String idColeccion
    ) {
        return this.coleccionService.deleteById(idColeccion);
    }

    @GetMapping("/{idColeccion}/hechos")
    public Mono<PageOutputDTO> getHechosColeccion(
            @PathVariable String idColeccion,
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
