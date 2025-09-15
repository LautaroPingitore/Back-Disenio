package dinamica.models.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import dinamica.models.entities.LocalidadD;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface IDLocalidadRepository extends JpaRepository<LocalidadD, Long> {
    LocalidadD findByNombreAndCiudad_Id(String nombre, String ciudad_id);
}