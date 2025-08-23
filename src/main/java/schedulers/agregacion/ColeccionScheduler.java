package schedulers.agregacion;

import org.springframework.context.annotation.Profile;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import services.agregacion.IColeccionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Profile("Agregacion")
@Component
public class ColeccionScheduler {
    private static final Logger logger = (Logger) LoggerFactory.getLogger(ColeccionScheduler.class);
    private final IColeccionService coleccionService;

    public ColeccionScheduler(IColeccionService coleccionService) {
        this.coleccionService = coleccionService;
    }

    @Scheduled(cron="0 0 * * * *")
    public void refrescarColecciones() {
        coleccionService.refactorizarHechosColeccion()
                .doOnSuccess(v -> logger.info("Colecciones refrescadas con exito"))
                .doOnError(e -> logger.error("Error al refrescar las colecciones: {}", e.getMessage()))
                .subscribe();
    }
}

