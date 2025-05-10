package controllers;

import models.dtos.input.PageInputDTO;
import models.dtos.output.ColeccionOutputDTO;
import models.dtos.output.PageOutputDTO;
import org.springframework.web.bind.annotation.*;
import services.IColeccionService;

@RestController
@RequestMapping("/colecciones")
public class ColeccionController {
    private IColeccionService coleccionService;

    public ColeccionController(IColeccionService coleccionService) {
        this.coleccionService = coleccionService;
    }

    @GetMapping("/health")
    public String health() {
        return "ColeccionController is up and running!";
    }

    @GetMapping
    public PageOutputDTO getAllColecciones(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit
    ) {
        PageInputDTO paginacion = new PageInputDTO(page, limit);

        return this.coleccionService.getAllColecciones(paginacion);
    }

    @PostMapping
    public ColeccionOutputDTO crearColeccion(
            @RequestParam
    )
}
