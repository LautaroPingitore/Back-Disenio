package agregacion.models.repositories;

import agregacion.models.entities.CiudadA;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IACiudadRepository extends JpaRepository<CiudadA, Long> {
}
