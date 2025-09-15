package dinamica.models.repositories;

import dinamica.models.entities.HechoDinamica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IDinamicaHechoRepository extends JpaRepository<HechoDinamica, Long> {
    public HechoDinamica findByTitulo(String titulo);
    public List<HechoDinamica> findAllBySePuedeModificarIsFalse();
}
