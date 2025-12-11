package agregacion.models.repositories;

import agregacion.models.entities.Consenso.ConsensoBasico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IConsensoRepository extends JpaRepository<ConsensoBasico, Long> {
}
