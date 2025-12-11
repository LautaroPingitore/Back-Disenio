package agregacion.models.repositories;

import agregacion.models.entities.LugarA;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IALugarRepository extends JpaRepository<LugarA,Long> {
    LugarA findByLatitudAndLongitud(Double latitud, Double longitud);
}
