package estadisticas.models.repositories;

import estadisticas.models.entities.DiaHechosSegunCategoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

@Repository
public interface IDiaHechosSegunCategoriaRepository extends JpaRepository<DiaHechosSegunCategoria, Long> {
    List<DiaHechosSegunCategoria> findAllByFechaCalculo(Date ultimaFecha);
}
