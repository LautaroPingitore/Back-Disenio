package models.repositories.dinamica.comunes;

import models.entities.Dinamica.clasesComunes.EtiquetaD;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDEtiquetaRepository extends JpaRepository<EtiquetaD, Long> {
    public EtiquetaD findByNombre(String nombre);
}
