package controllers.agregacion;

import models.dtos.input.ColeccionInputDTO;
import models.dtos.output.ColeccionOutputDTO;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import models.dtos.input.FiltroInputDTO;
import models.dtos.input.PageInputDTO;
import models.dtos.output.PageOutputDTO;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import services.agregacion.IColeccionService;
import services.agregacion.IHechoService;


@RestController
@RequestMapping("/esta/colecciones")
public class ColeccionController {

    private IColeccionService coleccionService;
    private IHechoService hechoService;

    public ColeccionController(IColeccionService coleccionService, IHechoService hechoService) {
        this.coleccionService = coleccionService;
        this.hechoService = hechoService;
    }

    @GetMapping("/health")
    public String health() {
        return "Coleccion Controller is up and running!";
    }

    @GetMapping
    public Mono<PageOutputDTO> getAllColecciones(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit

    ) {
        PageInputDTO paginacion = new PageInputDTO(page, limit);
        return this.coleccionService.getAllColecciones(paginacion);
    }

    @GetMapping("/{idColeccion}/hechos")
    public Mono<PageOutputDTO> getHechosColeccion(
            @PathVariable Long idColeccion,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit,
            @RequestParam(required = false) Long idCategoria,
            @RequestParam(required = false) String fechaInicio,
            @RequestParam(required = false) String fechaFin,
            @RequestParam(required = false) Long idPais,
            @RequestParam(required = false) String cargaOrigen
    ) {
        PageInputDTO paginacion = new PageInputDTO(page, limit);
        FiltroInputDTO filtro = new FiltroInputDTO(idCategoria, fechaInicio, fechaFin, idPais, cargaOrigen);

        return this.coleccionService.getAllHechosColeccion(idColeccion, paginacion, filtro);
    }

    @PostMapping("/new")
    public Mono<ColeccionOutputDTO> craeteColeccion(
            @RequestBody ColeccionInputDTO coleccionInputDTO
    ) {
        return this.coleccionService.create(coleccionInputDTO);
    }

}
