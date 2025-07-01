package models.repositories.agregacion.impl;

import models.dtos.input.PageInputDTO;
import models.entities.Agregacion.EstadoSolicitud;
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
    private final Map<Long, List<SolicitudEliminacion>> hechoToSolicitudes = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public SolicitudEliminacion save(SolicitudEliminacion solicitud) {
        Long id = solicitud.getId();

        if(id == null) {
            id = idGenerator.getAndIncrement();
            solicitud.setId(id);
        } else {
            List<SolicitudEliminacion> listaVieja = this.hechoToSolicitudes.get(solicitud.getHecho().getId());
            listaVieja.removeIf(s -> s.getId().equals(solicitud.getId()));
        }

        this.solicitudes.put(id, solicitud);
        this.hechoToSolicitudes
                .computeIfAbsent(solicitud.getHecho().getId(), k -> new ArrayList<>())
                .add(solicitud);

        return solicitud;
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
    public List<SolicitudEliminacion> getByIdHecho(PageInputDTO paginacion, Long id) {
        int starIndex = (paginacion.getPage() - 1) * paginacion.getLimit();

        List<SolicitudEliminacion> lista = this.hechoToSolicitudes.get(id);
        if(lista == null || lista.isEmpty()) {
            return new ArrayList<>();
        }

        int endIndex = Math.min(starIndex + paginacion.getLimit(), lista.size());

        return lista.subList(starIndex, endIndex);
    }

    @Override
    public List<SolicitudEliminacion> getAllByIdHecho(Long id) {
        return new ArrayList<>(this.hechoToSolicitudes.get(id));
    }

    @Override
    public Integer countAll() {
        return this.solicitudes.size();
    }
}
