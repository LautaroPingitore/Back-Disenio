package agregacion.models.repositories;


import agregacion.models.entities.CargaOrigen;
import agregacion.models.entities.CategoriaA;
import agregacion.models.entities.HechoAgregacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IAgregacionHechoRepository extends JpaRepository<HechoAgregacion, Long> {
    HechoAgregacion findByIdFuenteAndCargaOrigen(Long idFuente, CargaOrigen cargaOrigen);
    List <HechoAgregacion> getHechosSinColeccion();
    List <HechoAgregacion> findByCategoria(CategoriaA categoria);
}

