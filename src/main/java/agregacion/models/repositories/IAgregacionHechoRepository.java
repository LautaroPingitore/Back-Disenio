package agregacion.models.repositories;


import agregacion.models.entities.CargaOrigen;
import agregacion.models.entities.CategoriaA;
import agregacion.models.entities.HechoAgregacion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IAgregacionHechoRepository extends JpaRepository<HechoAgregacion, Long>, JpaSpecificationExecutor<HechoAgregacion> {
    Long countAllByEstaDisponibleIsTrue();
    List<HechoAgregacion> findAllByEstaDisponibleIsTrue(Pageable pageable);
    HechoAgregacion findByIdFuenteAndCargaOrigen(Long idFuente, CargaOrigen cargaOrigen);
    List <HechoAgregacion> findByCategoria(CategoriaA categoria);
    @Query("SELECT h FROM HechoAgregacion h WHERE h.coleccionesEnLasQueEsta IS EMPTY")
    List<HechoAgregacion> getHechosSinColeccion();
    Page<HechoAgregacion> findAll(Specification<HechoAgregacion> spec, Pageable pageable);
}

