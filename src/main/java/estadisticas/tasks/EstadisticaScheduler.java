package estadisticas.tasks;

import estadisticas.models.dto.api.hechos.HechoAgregacionResponse;
import estadisticas.models.dto.api.spam.SpamResponse;
import estadisticas.services.IEstadisticaService;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Date;
import java.util.List;

@Component
public class EstadisticaScheduler {
    private static final Logger logger = LoggerFactory.getLogger(EstadisticaScheduler.class);
    private final IEstadisticaService estadisticaService;

    @Value("${api.disilab.base-url}")
    private String api_agregacion;
    private WebClient webClient = WebClient.builder().baseUrl(api_agregacion).build();

    public EstadisticaScheduler(IEstadisticaService estadisticaService) {
        this.estadisticaService = estadisticaService;
    }

    @Scheduled(cron = "0 0 0 * * 0")
    @Transactional
    public void generarEstadisticasSemanalmente() {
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
            logger.info("Estadisticas generadas correctamente");
        } else {
            logger.error("Error al generar las estadisticas");
        }

    }
}
