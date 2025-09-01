package estatica.models.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import estatica.models.entities.LocalidadE;
import org.springframework.stereotype.Repository;

@Repository
public interface IELocalidadRepository extends JpaRepository<LocalidadE, Long>{
}
