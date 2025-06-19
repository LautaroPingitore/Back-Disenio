package schedulers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import services.dinamica.impl.DinamicaHechoService;

@Profile("Dinamica")
@Component
public class HechoScheduler {
    private static final Logger logger = LoggerFactory.getLogger(HechoScheduler.class);
    private final DinamicaHechoService hechoService;

    public HechoScheduler(DinamicaHechoService hechoService) {
        this.hechoService = hechoService;
    }

    // TODO agregar tiempo de verificacion en properties, no harcodeado
    @Scheduled(cron = "0 0 0 * * *")
    public void actualizarActualizacionesHechos() {
        hechoService.verificacionDiariaHechos()
                .doOnSuccess(v -> logger.info("Actualizacion de los hechos realizada"))
                .doOnError(e -> logger.error("Error al actualizar los hechos de actualizaciones: {}", e.getMessage()))
                .subscribe();
    }
}
