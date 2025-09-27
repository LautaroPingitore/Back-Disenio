package estatica.controllers;

import estatica.models.dto.output.EPageOutputDTO;
import estatica.models.entities.Notificador;
import estatica.services.IEstaticaHechoService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;


@RestController
@RequestMapping("/esta/priv/hechos")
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
    public Mono<EPageOutputDTO> importHechos(
            @PathVariable String link,
            @RequestHeader("URL") String url,
            @RequestHeader("TOKEN") String token,
            @RequestHeader("HEADER") String header
    ) {

        return this.hechoService.importHechos(new Notificador(url, token, header), link);
    }
}
