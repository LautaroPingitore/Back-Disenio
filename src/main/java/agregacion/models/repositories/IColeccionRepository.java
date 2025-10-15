package agregacion.models.repositories;

import agregacion.models.entities.Coleccion;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IColeccionRepository extends JpaRepository<Coleccion, Long> {
    List<Coleccion> findAllByEliminadoIsFalse(Pageable pageable);
    Long countByEliminadoIsFalse();
    Coleccion findByTitulo(String titulo);
    Coleccion findById(String id);
}
