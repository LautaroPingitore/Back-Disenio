package schedulers.dinamica;

import models.entities.Dinamica.HechoDinamica;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import services.dinamica.impl.DinamicaHechoService;

import java.util.Calendar;
import java.util.Date;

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

    // Solucion mejor para evitar ver todos los hechos editables
    @Autowired
    private TaskScheduler taskScheduler;

    public void cambiarPosibilidadEdicion(HechoDinamica hecho) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(hecho.getFechaCarga());
        cal.add(Calendar.DAY_OF_YEAR, 7);
        Date fechaEjecucion = cal.getTime();

        taskScheduler.schedule(() -> {
            this.hechoService.actualizarEdicion(hecho);
            logger.info("Actualizacion del hecho con el id {}(dinamica) realizada",  hecho.getId());
        }, fechaEjecucion);
    }
}
