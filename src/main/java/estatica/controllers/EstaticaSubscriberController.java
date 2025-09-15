package estatica.controllers;

import estatica.models.dto.input.SubscriptorInputDTO;
import estatica.services.IEstaticaHechoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import reactor.core.publisher.Mono;

@Controller
@RequestMapping("/esta/")
public class EstaticaSubscriberController {
    IEstaticaHechoService hechoService;

    public EstaticaSubscriberController(IEstaticaHechoService hechoService) {
        this.hechoService = hechoService;
    }

    @PostMapping("/subscribe")
    public Mono<Boolean> subscribe(
            @Valid @RequestBody SubscriptorInputDTO subscriptor
    ) {
        return this.hechoService.suscribir(subscriptor);
    }

    @PostMapping("/unsubscribe")
    public Mono<Boolean> unsubscribe(
            @NotEmpty @RequestBody String url
    ) {
        return this.hechoService.desuscribir(url);
    }
}
