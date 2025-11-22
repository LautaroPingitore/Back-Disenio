package agregacion.controllers.privada;

import agregacion.models.dto.input.hechosInput.HechoDinamicaInputDTO;
import agregacion.models.dto.input.hechosInput.HechoEstaticaInputDTO;
import agregacion.models.dto.input.hechosInput.HechoProxyInputDTO;
import agregacion.services.IHechoService;
import jakarta.transaction.Transactional;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@RestController
@RequestMapping("/agre/priv/hechos")
public class HechoController {
    private IHechoService hechoService;

    public HechoController(IHechoService hechoService) {
        this.hechoService = hechoService;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void inicializarDatos() {
        if(!hechoService.hayProxys()) {

            // Valores extraídos de tu imagen de Postman
            String urlEndpoint = "http://localhost:8080/api/priv/desastres/guardarHechos";
            String tokenPrivado = "GRUPO-28"; // El valor de {{priv_token}}
            String urlProxyCallback = "http://localhost:8080/agre/priv/hechos/proxy";
            String bearer = "rY3j0CD1b4hpJBNWwZvJkva2NhsGEukeS2pFQkjE2yMBmk6sdlGQ5ATQkpYo";

            WebClient webClient = WebClient.create(urlEndpoint);

            webClient.get()
                    .header("X-ADMIN-TOKEN", tokenPrivado)
                    .header("URL", urlProxyCallback)
                    .header("TOKEN", tokenPrivado)
                    .header("HEADER", "X-ADMIN-TOKEN")
                    .header("Authorization", "Bearer " + bearer)
                    .retrieve()
                    .toBodilessEntity()
                    .doOnSuccess(response -> System.out.println("Petición de desastres enviada. Status: " + response.getStatusCode()))
                    .doOnError(error -> System.err.println("Error al pedir desastres: " + error.getMessage()))
                    .subscribe();
        }
    }

    @PostMapping("/dinamica")
    public void crearHechoDinamica(
            @RequestBody HechoDinamicaInputDTO hecho
    ) {
        this.hechoService.crearHechoDinamica(hecho);
    }

    @PostMapping("/estatica")
    public void crearHechosEstatica(
            @RequestBody List<HechoEstaticaInputDTO> hechos
    ) {
        this.hechoService.crearHechosEstatica(hechos);
    }

    @PostMapping("/proxy")
    public void crearHechosProxy(
            @RequestBody List<HechoProxyInputDTO> hecho
    ) {
        this.hechoService.crearHechosProxy(hecho);
    }
}
