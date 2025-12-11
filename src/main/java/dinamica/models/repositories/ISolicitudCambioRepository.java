package dinamica.models.repositories;

import dinamica.models.entities.EstadoSolicitud;
import dinamica.models.entities.SolicitudCambio;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ISolicitudCambioRepository extends JpaRepository<SolicitudCambio, Long> {
    List<SolicitudCambio> getAllByHecho_Id(Long idHecho);
    Page<SolicitudCambio> findAll(Pageable pageable);

    Page<SolicitudCambio> findAllByEstado(EstadoSolicitud estado, Pageable pageable);
    void deleteAllByHecho_Id(Long idHecho);
}
