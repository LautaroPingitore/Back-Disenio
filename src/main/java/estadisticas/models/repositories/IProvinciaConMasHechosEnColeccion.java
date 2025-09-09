package estadisticas.models.repositories;

import estadisticas.models.entities.ProvinciaConMasHechosEnColeccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IProvinciaConMasHechosEnColeccion extends JpaRepository<ProvinciaConMasHechosEnColeccion, Long> {
}
