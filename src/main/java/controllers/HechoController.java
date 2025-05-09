package controllers;

import models.dtos.input.FiltroInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.entities.Utils.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import services.IHechoService;

import java.awt.print.Pageable;
import java.util.List;

@RestController
@RequestMapping("/hechos")
@CrossOrigin(origins = "https://localhost:3000")
public class HechoController {
    private IHechoService hechoService;

    public HechoController(IHechoService hechoService) {
        this.hechoService = hechoService;
    }

    @GetMapping
    public List<HechoOutputDTO> getAllHechos(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit,
            @RequestParam(required = false) Long idCategoria,
            @RequestParam(required = false) String fechaInicio,
            @RequestParam(required = false) String fechaFin,
            @RequestParam(required = false) Long idPais,
            @RequestParam(required = false) String cargaOrigen
    ) {
        Page paginacion = new Page(page, limit);
        FiltroInputDTO filtro = new FiltroInputDTO(idCategoria, fechaInicio, fechaFin, idPais, cargaOrigen);

        return this.hechoService.getAllHechos(paginacion, filtro);
    }




}
