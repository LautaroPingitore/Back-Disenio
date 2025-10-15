package estadisticas.controllers;

import _exceptions.validators.FormatoFecha;
import estadisticas.models.dto.api.hechos.HechoAgregacionResponse;
import estadisticas.models.dto.api.spam.SpamResponse;
import estadisticas.services.IDatosService;
import estadisticas.services.IEstadisticaService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/estadisticas")
public class EstadisticaController {
    private IDatosService datosService;
    private IEstadisticaService estadisticaService;
    @Value ("${api.disilab.base-url}")
    private String api_agregacion;

    public EstadisticaController(IEstadisticaService estadisticaService, IDatosService datosService) {
        this.estadisticaService = estadisticaService;
        this.datosService = datosService;
    }

    @PostMapping("/{date}")
    public ResponseEntity<?> crearEstadisticas(
    ) {
        WebClient webClient = WebClient.builder().baseUrl(api_agregacion).build();
        List<HechoAgregacionResponse> hechos = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/agre/hechos")
                        .build()
                )
                .retrieve()
                .bodyToFlux(HechoAgregacionResponse.class)
                .collectList()
                .block();

        Date ultimaEjecucion = this.estadisticaService.ultimaEjecucionEstadisticas();
        List<SpamResponse> spams = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/agre/spam")
                        .build()
                )
                .header("Ultima-Ejecucion", ultimaEjecucion.toString())
                .retrieve()
                .bodyToFlux(SpamResponse.class)
                .collectList()
                .block();

        Boolean exito = this.estadisticaService.generarEstadisticasHechos(hechos)
                && this.estadisticaService.generarEstadisticasSpam(spams);

        if(exito) {
            return ResponseEntity.status(201).body("Estadisticas generadas correctamente");
        } else {
            return ResponseEntity.status(500).body("Error al generar las estadisticas");
        }
    }

    @GetMapping("/categoria")
    public ResponseEntity<?> estCategoria() {
        try {
            var cat = this.datosService.getCategoriaConMasHechos();
            return ResponseEntity.status(200).body(cat);
        } catch (InternalError i) {
            return ResponseEntity.status(500).body(i.getMessage());
        }
    }

    @GetMapping("/provincia-categoria")
    public ResponseEntity<?> estProvinciaYCategoria() {
        try {
            var list = this.datosService.getProvinciaMasHechosDeCategoria();
            return ResponseEntity.status(200).body(list);
        } catch (InternalError i) {
            return ResponseEntity.status(500).body(i.getMessage());
        }
    }

    @GetMapping("/provincia-coleccion")
    public ResponseEntity<?> estProvinciaYColeccion() {
        try {
            var list = this.datosService.getProvinciaMasHechosDeColeccion();
            return ResponseEntity.status(200).body(list);
        } catch (InternalError i) {
            return ResponseEntity.status(500).body(i.getMessage());
        }
    }

    @GetMapping("/spam")
    public ResponseEntity<?> recibirSpam() {
        try {
            var spam = this.datosService.getSpam();
            return ResponseEntity.status(200).body(spam);
        } catch (InternalError i) {
            return ResponseEntity.status(500).body(i.getMessage());
        }
    }

    // Se podria tener un id por tabla y que aca se reciba el id de dicha tabla o ninguna para exportar todo
    @GetMapping("/exportarCsv")
    public ResponseEntity<?> exportarTodo() {
        return null;
    }
}
