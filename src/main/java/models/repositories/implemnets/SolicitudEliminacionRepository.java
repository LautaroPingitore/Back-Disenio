package models.repositories.implemnets;

import org.springframework.stereotype.Repository;
import models.repositories.ISolicitudEliminacioRepository;
import models.entities.SolicitudEliminacion;
import java.util.List;
import java.util.ArrayList;

@Repository
public class SolicitudEliminacionRepository implements ISolicitudEliminacioRepository {

    private List<SolicitudEliminacion> solicitudesEliminacion;
    private Long nextId;


    public SolicitudEliminacionRepository() {
        this.solicitudesEliminacion = new ArrayList<>();
        this.nextId = 0L;
    }

    @Override
    public void guardarSolicitudEliminacion(SolicitudEliminacion solicitud) {
        solicitud.setId(this.nextId);
        this.solicitudesEliminacion.add(solicitud);
        this.nextId++;
    }

    @Override
    public void eliminarSolicitudEliminacion(SolicitudEliminacion solicitud) {
        this.solicitudesEliminacion.remove(solicitud);
    }

    @Override
    public List<SolicitudEliminacion> obtenerSolicitudEliminacion() {
        return this.solicitudesEliminacion;
    }

    @Override
    public SolicitudEliminacion obtenerSolicitudEliminacionPorId(Long id) {
        return this.solicitudesEliminacion.stream()
                .filter(solicitud -> solicitud.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Integer countAll() {
        return this.solicitudesEliminacion.size();
    }


}
