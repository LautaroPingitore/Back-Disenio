package models.repositories.dinamica.comunes;

import models.entities.Dinamica.clasesComunes.CiudadD;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDCiudadRepository extends JpaRepository<CiudadD, Long> {
    public CiudadD findByNombreAndPaisOrigen_Id(String nombre, Long idPais);
}
