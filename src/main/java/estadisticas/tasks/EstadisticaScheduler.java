package estadisticas.tasks;

import estadisticas.services.IEstadisticaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class EstadisticaScheduler {
    private static final Logger logger = LoggerFactory.getLogger(EstadisticaScheduler.class);
    private final IEstadisticaService estadisticaService;

    @Value("${api.disilab.base-url}")
    private String api_agregacion;

    public EstadisticaScheduler(IEstadisticaService estadisticaService) {
        this.estadisticaService = estadisticaService;
    }

    @Scheduled(cron = "0 0 0 * * 0")
    public void generarEstadisticasSemanalmente() {

    }
}
