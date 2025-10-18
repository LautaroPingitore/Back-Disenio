package agregacion.models.repositories;

import agregacion.models.entities.EstadoSolicitud;
import agregacion.models.entities.SolicitudEliminacion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ISolicitudEliminacioRepository extends JpaRepository<SolicitudEliminacion, Long> {
    List<SolicitudEliminacion> findAllByHechoId(Long hechoId);
    Page<SolicitudEliminacion> findAllByHechoId(Long hechoId, Pageable paginacion);

    Long countByHecho_Id(Long hechoId);

    Long countByEstado(EstadoSolicitud estado);
    Page<SolicitudEliminacion> findAllByEstado(EstadoSolicitud estado, Pageable paginacion);
}
