package schedulers;

import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import services.IColeccionService;

import java.util.logging.Logger;

@Component
public class ColeccionScheduler {
    private static final Logger logger = (Logger) LoggerFactory.getLogger(ColeccionScheduler.class);
    private final IColeccionService coleccionService;

    public ColeccionScheduler(IColeccionService coleccionService) {
        this.coleccionService = coleccionService;
    }

    @Scheduled(cron="* 0 * * * *")
    public void refrescarColecciones() {
        // TODO: Se debe llamar al service para que este llame a la funcion refactorizar de cada coleccion
    }
}
