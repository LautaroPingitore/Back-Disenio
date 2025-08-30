package dinamica.models.repositories;

import dinamica.models.entities.CiudadD;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDCiudadRepository extends JpaRepository<CiudadD, Long> {
    public CiudadD findByNombreAndPaisOrigen_Id(String nombre, Long idPais);
}
