package agregacion.tasks;

import agregacion.services.IHechoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;

public class HechoScheduler {
    private static final Logger logger = (Logger) LoggerFactory.getLogger(HechoScheduler.class);
    private IHechoService hechoService;

    public HechoScheduler(IHechoService hechoService) {
        this.hechoService = hechoService;
    }

    @Scheduled(cron = "0 0 0 * * 0")
    public void consensuarHechos() {
        this.hechoService.consensuarHechos()
                .doOnSuccess(v -> logger.info("Hechos consensuados con exito"))
                .doOnError(e -> logger.error("Error al consensuar los hechos: {}", e.getMessage()))
                .subscribe();
    }
}
