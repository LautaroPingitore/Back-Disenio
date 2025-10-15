package estadisticas.models.repositories;

import estadisticas.models.entities.CategoriaConMasHechos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ICategoriaConMasHechosRepository extends JpaRepository<CategoriaConMasHechos, Long> {
    CategoriaConMasHechos findTopByOrderByFechaDesc();
}
