package models.repositories.impl.dinamica;

import models.entities.Dinamica.SolicitudCambio;
import models.repositories.ISolicitudCambioRepository;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class DinamicaSolicitudCambioRepository implements ISolicitudCambioRepository {
    private final Map<Long, SolicitudCambio> solicitudes = new HashMap<>();
    private final Map<Long, Long> solicitudToHecho = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public SolicitudCambio save(SolicitudCambio solicitudCambio) {
        Long id = idGenerator.getAndIncrement();
        solicitudCambio.setId(id);
        this.solicitudes.put(id, solicitudCambio);
        this.solicitudToHecho.put(solicitudCambio.getIdHecho(), id);
        return solicitudCambio;
    }

    @Override
    public SolicitudCambio getById(Long id) {
        return this.solicitudes.get(id);
    }

    @Override
    public void deleteById(Long id) {
        if(this.solicitudes.get(id) == null) return;

        this.solicitudToHecho.remove(this.solicitudes.get(id).getIdHecho());
        this.solicitudes.remove(id);
    }

}
