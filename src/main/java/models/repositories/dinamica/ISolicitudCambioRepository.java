package models.repositories.dinamica;

import models.entities.Dinamica.SolicitudCambio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ISolicitudCambioRepository extends JpaRepository<SolicitudCambio, Long> {
    public List<SolicitudCambio> getAllByHecho(Long idHecho);
}
