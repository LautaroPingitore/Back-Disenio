package agregacion.models.repositories;

import agregacion.models.entities.EstadoSolicitud;
import agregacion.models.entities.SolicitudEliminacion;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ISolicitudEliminacioRepository extends JpaRepository<SolicitudEliminacion, Long> {
    List<SolicitudEliminacion> findAllByHechoId(Long hechoId);
    List<SolicitudEliminacion> findAllByHechoId(Long hechoId, Pageable paginacion);

    Long countAllByHecho_Id(Long hechoId);
    List<SolicitudEliminacion> findAllByEstado(EstadoSolicitud estado, Pageable paginacion);
    Long countAllByEstado(EstadoSolicitud estado);
    Long countAll();
}
