package agregacion.models.entities.Filtro;

import agregacion.models.entities.CargaOrigen;
import agregacion.models.entities.Coleccion;
import agregacion.models.entities.HechoAgregacion;
import agregacion.models.entities.LugarA;
import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;

import java.sql.Date;

public class HechoSpecifications {
    public static Specification<HechoAgregacion> perteneceAColeccion(String idColeccion) {
        return (root, query, criteriaBuilder) -> {
            // Hacemos un JOIN desde HechoAgregacion hacia su lista de colecciones.
            Join<HechoAgregacion, Coleccion> coleccionJoin = root.join("coleccionesEnLasQueEsta");
            // Y luego filtramos por el ID de la colección.
            return criteriaBuilder.equal(coleccionJoin.get("id"), idColeccion);
        };
    }

    public static Specification<HechoAgregacion> conCategoria(String categoria) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("categoria").get("nombre"), categoria);
    }

    /**
     * Crea una especificación para filtrar hechos después de una fecha de inicio.
     */
    public static Specification<HechoAgregacion> conFechaDesde(Date fechaInicio) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.greaterThanOrEqualTo(root.get("fechaAcontecimiento"), fechaInicio);
    }

    /**
     * Crea una especificación para filtrar hechos antes de una fecha de fin.
     */
    public static Specification<HechoAgregacion> conFechaHasta(Date fechaFin) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.lessThanOrEqualTo(root.get("fechaAcontecimiento"), fechaFin);
    }

    /**
     * Crea una especificación para filtrar por localidad.
     * Esto requiere un JOIN con la entidad LugarA.
     */
    public static Specification<HechoAgregacion> conLocalidad(String localidad) {
        return (root, query, criteriaBuilder) -> {
            Join<HechoAgregacion, LugarA> lugarJoin = root.join("lugar");
            return criteriaBuilder.equal(lugarJoin.get("localidad"), localidad);
        };
    }

    /**
     * Crea una especificación para filtrar por ciudad.
     * Esto también requiere un JOIN con la entidad LugarA.
     */
    public static Specification<HechoAgregacion> conCiudad(String ciudad) {
        return (root, query, criteriaBuilder) -> {
            Join<HechoAgregacion, LugarA> lugarJoin = root.join("lugar");
            return criteriaBuilder.equal(lugarJoin.get("ciudad"), ciudad);
        };
    }

    /**
     * Crea una especificación para filtrar por provincia.
     * Esto también requiere un JOIN con la entidad LugarA.
     */
    public static Specification<HechoAgregacion> conProvincia(String provincia) {
        return (root, query, criteriaBuilder) -> {
            Join<HechoAgregacion, LugarA> lugarJoin = root.join("lugar");
            return criteriaBuilder.equal(lugarJoin.get("provincia"), provincia);
        };
    }

    /**
     * Crea una especificación para filtrar por el origen de la carga (enum).
     */
    public static Specification<HechoAgregacion> conCargaOrigen(CargaOrigen cargaOrigen) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("cargaOrigen"), cargaOrigen);
    }
}
