package controllers.proxy;

import models.dtos.input.PageInputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.SwaggerHechoOutputDTO;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import services.proxy.ISwaggerHechoService;

@RestController
@RequestMapping("/api/desastres")
public class SwaggerHechoController {
    private final ISwaggerHechoService swaggerHechoService;

    public SwaggerHechoController(ISwaggerHechoService swaggerHechoService) {
        this.swaggerHechoService = swaggerHechoService;
    }

    @GetMapping
    public Mono<PageOutputDTO> getAllHechos(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit)
    {
        PageInputDTO paginacion = new PageInputDTO(page, limit);
        return this.swaggerHechoService.getAllHechos(paginacion);
    }

    @GetMapping("/{id}")
    public Mono<SwaggerHechoOutputDTO> getHechoById(@PathVariable Long id) {
        return this.swaggerHechoService.getHechoById(id);
    }
}
