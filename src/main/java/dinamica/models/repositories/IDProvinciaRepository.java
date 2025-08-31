package dinamica.models.repositories;

import dinamica.models.entities.PaisD;
import dinamica.models.entities.ProvinciaD;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDProvinciaRepository extends JpaRepository<ProvinciaD, Long> {
    ProvinciaD findByNombreAndPaisOrigen_Id(String nombre, Long paisOrigenId);
}
