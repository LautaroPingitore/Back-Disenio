package dinamica.models.repositories;

import dinamica.models.entities.LugarD;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDLugarRepository extends JpaRepository<LugarD, Long> {
    LugarD findByLatitudAndLongitud(Long latitud, Long longitud);
}
