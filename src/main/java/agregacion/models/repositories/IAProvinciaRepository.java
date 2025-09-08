package agregacion.models.repositories;

import agregacion.models.entities.ProvinciaA;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IAProvinciaRepository extends JpaRepository<ProvinciaA,Long> {
}
