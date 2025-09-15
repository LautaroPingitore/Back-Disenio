package agregacion.models.repositories;

import agregacion.models.entities.Normalizacion.StringRaiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface INormalizadorRepository extends JpaRepository<StringRaiz, Long> {
    StringRaiz findByRaiz(String raiz);
}
