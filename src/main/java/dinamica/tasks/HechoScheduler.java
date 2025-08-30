package dinamica.tasks;

import dinamica.models.entities.HechoDinamica;
import dinamica.models.repositories.IDinamicaHechoRepository;
import dinamica.services.IDinamicaHechoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import dinamica.services.impl.DinamicaHechoService;

import java.util.Calendar;
import java.util.Date;

@Component
public class HechoScheduler {
    private static final Logger logger = LoggerFactory.getLogger(HechoScheduler.class);
    private final IDinamicaHechoService hechoService;

    public HechoScheduler(IDinamicaHechoService hechoService) { this.hechoService = hechoService; }

    @Scheduled(cron = "0 0 0 * * *")
    public void actualizarActualizacionesHechos() {
        hechoService.verificacionDiariaHechos()
                .doOnSuccess(v -> logger.info("Actualizacion de los hechos realizada"))
                .doOnError(e -> logger.error("Error al actualizar los hechos de actualizaciones: {}", e.getMessage()))
                .subscribe();
    }
}
