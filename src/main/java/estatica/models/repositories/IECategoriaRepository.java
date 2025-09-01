package estatica.models.repositories;

import estatica.models.entities.CategoriaE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IECategoriaRepository extends JpaRepository<CategoriaE, Long>{
}
