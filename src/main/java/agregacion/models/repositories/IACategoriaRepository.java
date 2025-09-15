package agregacion.models.repositories;

import agregacion.models.entities.CategoriaA;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IACategoriaRepository extends JpaRepository<CategoriaA,Long> {
    CategoriaA findByNombre(String nombre);
}

