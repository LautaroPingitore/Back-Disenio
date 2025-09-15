package agregacion.models.repositories;

import agregacion.models.entities.Spam.TextoSpam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ISpamRepository extends JpaRepository<TextoSpam, Long> {
    java.util.List<TextoSpam> findAllByEsSpam(Boolean esSpam);
}
