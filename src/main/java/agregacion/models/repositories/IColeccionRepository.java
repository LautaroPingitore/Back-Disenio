package agregacion.models.repositories;

import agregacion.models.entities.Coleccion;
import agregacion.models.entities.HechoAgregacion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IColeccionRepository extends JpaRepository<Coleccion, Long> {
    Page<Coleccion> findAllByEliminadoIsFalse(Pageable pageable);
    Page<Coleccion> findAllByEliminadoIsFalseAndHechosIsNotEmptyOrderByFechaCargaDesc(Pageable pageable);
    Long countByEliminadoIsFalse();
    Coleccion findByTitulo(String titulo);
    Coleccion findById(String id);

    Coleccion findByIdAndEliminadoIsFalse(String id);

    void deleteById(String id);
}
