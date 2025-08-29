package models.repositories.dinamica.comunes;

import models.entities.Dinamica.clasesComunes.PaisD;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDPaisRepository extends JpaRepository<PaisD, Long> {
    public PaisD findByNombre(String nombre);
}
