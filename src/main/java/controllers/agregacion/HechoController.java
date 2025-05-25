package controllers.agregacion;

import models.dtos.input.FiltroInputDTO;
import models.dtos.input.HechoInputDTO;
import models.dtos.input.PageInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.dtos.output.PageOutputDTO;
import org.springframework.web.bind.annotation.*;
import services.agregacion.IHechoService;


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
    public PageOutputDTO getAllHechos(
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

        return this.hechoService.getAllHechos(paginacion, filtro);
    }

    @PostMapping("/new")
    public HechoOutputDTO craeteHecho(HechoInputDTO hechoInputDTO) {
        return this.hechoService.create(hechoInputDTO);
    }




}
