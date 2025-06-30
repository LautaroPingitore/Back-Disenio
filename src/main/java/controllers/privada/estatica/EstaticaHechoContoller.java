package controllers.privada.estatica;

import models.dtos.input.PageInputDTO;
import models.dtos.output.PageOutputDTO;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import services.estatica.IEstaticaHechoService;

@Profile("Estatica")
@RestController
@RequestMapping("/priv/esta/hechos")
public class EstaticaHechoContoller {
    private IEstaticaHechoService hechoService;

    public EstaticaHechoContoller(IEstaticaHechoService hechoService) {
        this.hechoService = hechoService;
    }

    @RequestMapping("/health")
    public String health() {
        return "Coleccion Controller is up and running!";
    }

    @PostMapping("{link}")
    public Mono<PageOutputDTO> importHechos(
            @PathVariable String link
    ) {
        return this.hechoService.importHechos(link);
    }

    @GetMapping
    public Mono<PageOutputDTO> getAllHechos(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit
    ) {
        PageInputDTO pageInputDTO = new PageInputDTO(page, limit);
        return this.hechoService.getAllHechos(pageInputDTO);
    }
}
