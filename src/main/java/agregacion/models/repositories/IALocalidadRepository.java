package agregacion.models.repositories;

import agregacion.models.entities.LocalidadA;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IALocalidadRepository extends JpaRepository<LocalidadA,Long> {
}
