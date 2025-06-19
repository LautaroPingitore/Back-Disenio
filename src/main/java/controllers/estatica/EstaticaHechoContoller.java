package controllers.estatica;

import models.dtos.output.PageOutputDTO;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import services.estatica.IEstaticaHechoService;

@Profile("Estatica")
@RestController
@RequestMapping("/esta/hechos")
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
            @PathVariable(required = false) String link
    ) {
        return this.hechoService.importHechos(link, "csv");
    }
}
