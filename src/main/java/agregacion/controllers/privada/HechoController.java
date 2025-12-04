package agregacion.controllers.privada;

import agregacion.models.dto.input.hechosInput.HechoDinamicaInputDTO;
import agregacion.models.dto.input.hechosInput.HechoEstaticaInputDTO;
import agregacion.models.dto.input.hechosInput.HechoProxyInputDTO;
import agregacion.models.dto.output.HechoAgregacionOutputDTO;
import agregacion.services.IHechoService;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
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
    public void inicializarDatosProxy() {
        if(!this.hechoService.hayProxys()) {

            // Valores extraídos de tu imagen de Postman
            String urlEndpoint = "http://localhost:8080/api/priv/desastres/guardarHechos";
            String tokenPrivado = "GRUPO-28"; // El valor de {{priv_token}}
            String urlProxyCallback = "http://localhost:8080/agre/priv/hechos/proxy";
            String bearer = "rY3j0CD1b4hpJBNWwZvJkva2NhsGEukeS2pFQkjE2yMBmk6sdlGQ5ATQkpYo";

            WebClient webClient = WebClient.create(urlEndpoint);

            webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .queryParam("limit", 50)
                            .build())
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

    @EventListener(ApplicationReadyEvent.class)
    public void inicializarDatosEstatica() {
        if(!this.hechoService.hayEstaticas()) {
            String urlEndpoint = "http://localhost:8080/esta/priv/hechos";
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

    // Para las estadisticas
    @GetMapping("/all")
    public ResponseEntity<List<HechoAgregacionOutputDTO>> getAllHechos() {
        List<HechoAgregacionOutputDTO> hechos = this.hechoService.getAll();
        return ResponseEntity.status(200).body(hechos);
    }

    // Para tests y para forzar la ejecucion del scheduler manualmente
    @PostMapping("/consensuar")
    public ResponseEntity<String> consensuarHechos() {
        this.hechoService.consensuarHechos()
                .doOnSuccess(v -> System.out.println("Hechos consensuados con exito"))
                .doOnError(e -> System.err.println("Error al consensuar los hechos: " + e.getMessage()))
                .subscribe();

        return ResponseEntity.status(202).body("Proceso de consensuación iniciado");
    }
}
