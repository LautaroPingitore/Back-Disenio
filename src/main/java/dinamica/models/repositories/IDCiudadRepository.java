package dinamica.models.repositories;

import dinamica.models.entities.CiudadD;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDCiudadRepository extends JpaRepository<CiudadD, Long> {
    CiudadD findByNombreAndProvincia_Id(String nombre, String provinciaId);
}
