package agregacion.models.repositories;

import agregacion.models.entities.SolicitudEliminacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ISolicitudEliminacioRepository extends JpaRepository<SolicitudEliminacion, Long> {
    public List<SolicitudEliminacion> findAllByHechoId(Long hechoId);
}
