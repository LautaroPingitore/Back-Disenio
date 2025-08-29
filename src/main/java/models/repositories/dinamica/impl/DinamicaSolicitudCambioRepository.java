//package models.repositories.dinamica.impl;
//
//import models.entities.Dinamica.SolicitudCambio;
//import models.repositories.dinamica.ISolicitudCambioRepository;
//import org.springframework.context.annotation.Profile;
//import org.springframework.stereotype.Repository;
//
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.Objects;
//import java.util.concurrent.atomic.AtomicLong;
//
//@Profile("Dinamica")
//@Repository
//public class DinamicaSolicitudCambioRepository implements ISolicitudCambioRepository {
//    private final Map<Long, SolicitudCambio> solicitudes = new HashMap<>();
//    private final Map<Long, Long> solicitudToHecho = new HashMap<>();
//    private final AtomicLong idGenerator = new AtomicLong(1);
//
//    @Override
//    public SolicitudCambio save(SolicitudCambio solicitudCambio) {
//        Long id = idGenerator.getAndIncrement();
//        solicitudCambio.setId(id);
//        this.solicitudes.put(id, solicitudCambio);
//        this.solicitudToHecho.put(solicitudCambio.getIdHecho(), id);
//        return solicitudCambio;
//    }
//
//    @Override
//    public SolicitudCambio getById(Long id) {
//        return this.solicitudes.get(id).getResuelta() ? null : this.solicitudes.get(id);
//    }
//
//    @Override
//    public List<SolicitudCambio> getAllByHecho(Long idHecho) {
//        return this.solicitudes.values().stream()
//                .filter(s -> !s.getResuelta() && Objects.equals(s.getIdHecho(), idHecho))
//                .toList();
//    }
//
//    @Override
//    public Boolean deleteById(Long id) {
//        if(this.solicitudes.get(id) == null) return false;
//
//        this.solicitudes.get(id).setResuelta(true);
//        return true;
//    }
//
//}
