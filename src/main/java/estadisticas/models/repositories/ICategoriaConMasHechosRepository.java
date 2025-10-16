package estadisticas.models.repositories;

import estadisticas.models.entities.CategoriaConMasHechos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICategoriaConMasHechosRepository extends JpaRepository<CategoriaConMasHechos, Long> {
    CategoriaConMasHechos findTopByOrderByFechaCalculoDesc();
}
