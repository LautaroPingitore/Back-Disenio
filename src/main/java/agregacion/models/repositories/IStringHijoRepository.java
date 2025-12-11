package agregacion.models.repositories;

import agregacion.models.entities.Normalizacion.StringHijo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IStringHijoRepository extends JpaRepository<StringHijo, Long> {
    StringHijo findByHijoLimpio(String hijoLimpio);
    StringHijo findByHijo(String hijo);
}
