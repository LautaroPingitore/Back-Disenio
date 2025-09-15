package estatica.models.repositories;

import estatica.models.entities.pub_sub.SubscriptorE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IESubscriptorRepository extends JpaRepository<SubscriptorE, Long> {
    SubscriptorE findByUrl(String url);
}
