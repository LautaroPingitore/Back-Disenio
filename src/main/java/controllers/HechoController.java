package controllers;

import models.dtos.input.FiltroInputDTO;
import models.dtos.input.HechoInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.entities.Utils.Page;
import org.springframework.web.bind.annotation.*;
import services.IHechoService;

import java.util.List;

@RestController
@RequestMapping("/hechos")
public class HechoController {
    private IHechoService hechoService;

    public HechoController(IHechoService hechoService) {
        this.hechoService = hechoService;
    }

    @GetMapping("/health")
    public String health() {
        return "HechoController is up and running!";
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

    @PostMapping("/new")
    public HechoOutputDTO craeteHecho(HechoInputDTO hechoInputDTO) {
        return this.hechoService.crear(hechoInputDTO);
    }




}
