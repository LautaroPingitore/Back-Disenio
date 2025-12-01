package agregacion.models.repositories;

import agregacion.models.entities.Spam.TextoSpam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

@Repository
public interface ISpamRepository extends JpaRepository<TextoSpam, Long> {
    List<TextoSpam> findAllByEsSpam(Boolean esSpam);
    Long countAllByEsSpamAndFechaCreacionAfter(Boolean esSpam, Date fechaCreacion);
}
