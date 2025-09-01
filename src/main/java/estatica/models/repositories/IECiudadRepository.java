package estatica.models.repositories;

import estatica.models.entities.CiudadE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IECiudadRepository extends JpaRepository<CiudadE, Long>{
}
