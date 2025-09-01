package estatica.models.repositories;

import estatica.models.entities.ProvinciaE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IEProvinciaRepository extends JpaRepository<ProvinciaE, Long>{
}
