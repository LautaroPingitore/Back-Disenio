package estatica.models.repositories;

import estatica.models.entities.HechoEstatica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IEstaticaHechoRepository extends JpaRepository<HechoEstatica, Long> {
}

