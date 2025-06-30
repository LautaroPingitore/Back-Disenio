package controllers.Publica.agregacion;

import models.dtos.input.PageInputDTO;
import models.dtos.input.agregacion.FiltroInputDTO;
import models.dtos.output.PageOutputDTO;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import services.agregacion.IColeccionService;

@Profile("Agregacion")
@RestController
@RequestMapping("/agre/colecciones")
public class PublicColeccionController {

    private IColeccionService coleccionService;

    public PublicColeccionController(IColeccionService coleccionService) {
        this.coleccionService = coleccionService;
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

}
