package models.repositories.dinamica.comunes;

import models.entities.Dinamica.clasesComunes.CategoriaD;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDCategoriaRepository extends JpaRepository<CategoriaD, Long> {
    public CategoriaD findByNombre(String nombre);
}
