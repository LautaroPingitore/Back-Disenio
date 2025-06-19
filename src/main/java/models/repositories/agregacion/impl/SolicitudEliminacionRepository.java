package models.repositories.agregacion.impl;

import models.dtos.input.PageInputDTO;
import models.repositories.agregacion.ISolicitudEliminacioRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import models.entities.Agregacion.SolicitudEliminacion;

import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Profile("Agregacion")
@Repository
public class SolicitudEliminacionRepository implements ISolicitudEliminacioRepository {
    private final Map<Long, SolicitudEliminacion> solicitudes = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public SolicitudEliminacion save(SolicitudEliminacion solicitud) {
        if(solicitud.getId() == null) {
            Long id = idGenerator.getAndIncrement();
            solicitud.setId(id);
            this.solicitudes.put(id, solicitud);
        } else {
            this.solicitudes.put(solicitud.getId(), solicitud);
        }
        return solicitud;
    }

    @Override
    public Boolean deleteBySolicitud(SolicitudEliminacion solicitud) {
        if(solicitud.getId() == null) return false;
        if(this.solicitudes.get(solicitud.getId()) == null) return false;

        this.solicitudes.remove(solicitud.getId());
        return true;
    }

    @Override
    public List<SolicitudEliminacion> getAll() {
        return new ArrayList<>(this.solicitudes.values());
    }

    @Override
    public List<SolicitudEliminacion> getAllByPage(PageInputDTO paginacion) {
        int starIndex = (paginacion.getPage() - 1) * paginacion.getLimit();
        int endIndex = Math.min(starIndex + paginacion.getLimit(), this.countAll());

        List<SolicitudEliminacion> solicitudes = new ArrayList<>(this.solicitudes.values());
        return solicitudes.subList(starIndex, endIndex);
    }

    @Override
    public SolicitudEliminacion getById(Long id) {
        return this.solicitudes.get(id);
    }

    @Override
    public Integer countAll() {
        return this.solicitudes.size();
    }
}
