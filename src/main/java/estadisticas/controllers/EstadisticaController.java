package estadisticas.controllers;

import _exceptions.validators.FormatoFecha;
import estadisticas.models.dto.api.hechos.HechoAgregacionResponse;
import estadisticas.models.dto.api.spam.SpamResponse;
import estadisticas.services.IDatosService;
import estadisticas.services.IEstadisticaService;
import estadisticas.services.IExportadorService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import java.io.IOException;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/estadisticas")
public class EstadisticaController {
    private IDatosService datosService;
    private IEstadisticaService estadisticaService;
    private IExportadorService exportadorService;
    @Value ("${api.disilab.base-url}")
    private String api_agregacion;

    public EstadisticaController(IEstadisticaService estadisticaService, IDatosService datosService,
                                 IExportadorService exportadorService) {
        this.estadisticaService = estadisticaService;
        this.datosService = datosService;
        this.exportadorService = exportadorService;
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
    @GetMapping("/exportarCsv/{tableName}")
    public void exportarCsv(@PathVariable String tableName, HttpServletResponse response) {
        try {
            // 1. Preparamos el nombre del archivo que se descargará.
            String filename = tableName + "_export.csv";

            // 2. Establecemos las cabeceras HTTP para indicar que es un archivo CSV descargable.
            response.setContentType("text/csv; charset=UTF-8");
            response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"");

            // 3. Llamamos al servicio para que genere el contenido del CSV y lo escriba
            // directamente en el cuerpo de la respuesta HTTP.
            exportadorService.exportTabla(tableName, response.getWriter());

        } catch (IllegalArgumentException e) {
            // Este error lo lanzamos en el 'default' del switch del servicio.
            // Respondemos con un error 400 (Bad Request).
            response.setStatus(HttpStatus.BAD_REQUEST.value());
            try {
                response.getWriter().write("Error: Recurso no valido para exportacion - " + e.getMessage());
            } catch (IOException ioException) {
                // Si falla la escritura del error, no hacemos nada más.
            }
        } catch (IOException e) {
            // Este error ocurre si hay un problema al escribir la respuesta.
            // Respondemos con un error 500 (Internal Server Error).
            response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        }
    }
}
