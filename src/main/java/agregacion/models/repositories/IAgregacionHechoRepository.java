package agregacion.models.repositories;


import agregacion.models.entities.CargaOrigen;
import agregacion.models.entities.HechoAgregacion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IAgregacionHechoRepository extends JpaRepository<HechoAgregacion, Long>, JpaSpecificationExecutor<HechoAgregacion> {
    Page<HechoAgregacion> findAllByEstaDisponibleIsTrueAndMultimediaNotEmptyOrderByFechaAcontecimientoDesc(Pageable pageable);
    HechoAgregacion findByIdFuenteAndCargaOrigen(Long idFuente, CargaOrigen cargaOrigen);

    @Query("SELECT h FROM HechoAgregacion h WHERE h.coleccionesEnLasQueEsta IS EMPTY")
    List<HechoAgregacion> getHechosSinColeccion();
    Page<HechoAgregacion> findAll(Specification<HechoAgregacion> spec, Pageable pageable);

    List<HechoAgregacion> findAllByEstaDisponibleIsTrue();

    List<HechoAgregacion> findAllByCategoria(String categoria);

    HechoAgregacion findFirstByCargaOrigen(CargaOrigen cargaOrigen);

    HechoAgregacion findByTituloAndCargaOrigen(String titulo, CargaOrigen cargaOrigen);

    @Query("SELECT MAX(h.idFuente) FROM HechoAgregacion h WHERE h.cargaOrigen = :cargaOrigen")
    Long findMaxIdFuenteByCargaOrigen(@Param("cargaOrigen") CargaOrigen cargaOrigen);
}

