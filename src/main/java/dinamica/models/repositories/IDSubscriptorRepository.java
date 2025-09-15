package dinamica.models.repositories;

import dinamica.models.entities.pub_sub.Subscriptor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDSubscriptorRepository extends JpaRepository<Subscriptor, Long> {
    Subscriptor findByUrl(String url);
}
