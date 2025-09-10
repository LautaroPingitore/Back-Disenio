package estadisticas.models.repositories;

import estadisticas.models.entities.CantSpam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICantSpamRepository extends JpaRepository<CantSpam, Long> {
    CantSpam findTopByOrderByFechaCalculoDesc();
}
