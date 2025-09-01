package estatica.models.repositories;

import estatica.models.entities.LugarE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IELugarRepository extends JpaRepository<LugarE, Long>{
}
