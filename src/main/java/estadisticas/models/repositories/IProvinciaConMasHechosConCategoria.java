package estadisticas.models.repositories;

import estadisticas.models.entities.ProvinciaConMasHechosConCategoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IProvinciaConMasHechosConCategoria extends JpaRepository<ProvinciaConMasHechosConCategoria, Long> {
}
