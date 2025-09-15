package dinamica.models.repositories;

import dinamica.models.entities.SolicitudCambio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ISolicitudCambioRepository extends JpaRepository<SolicitudCambio, Long> {
    public List<SolicitudCambio> getAllByHecho_Id(Long idHecho);
    void deleteAllByHecho_Id(Long idHecho);
}
