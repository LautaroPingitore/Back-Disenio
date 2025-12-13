package agregacion.models.entities.Filtro;

import agregacion.models.entities.*;
import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;

import java.sql.Date;

public class HechoSpecifications {
    public static Specification<HechoAgregacion> esteDisponible() {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.isTrue(root.get("estaDisponible"));
    }

    public static Specification<HechoAgregacion> perteneceAColeccion(String idColeccion) {
        return (root, query, criteriaBuilder) -> {
            // Hacemos un JOIN desde HechoAgregacion hacia su lista de colecciones.
            Join<HechoAgregacion, Coleccion> coleccionJoin = root.join("coleccionesEnLasQueEsta");
            // Y luego filtramos por el ID de la colección.
            return criteriaBuilder.equal(coleccionJoin.get("id"), idColeccion);
        };
    }

    /**
     * Filtra los hechos que tengan una etiqueta cuyo nombre sea igual
     * al nombre del metodo de consenso (ej: "Curacion Basica", "Mayoria Simple").
     */
    public static Specification<HechoAgregacion> esCurado(String nombreMetodoConsenso) {
        return (root, query, criteriaBuilder) -> {
            // 1. Evitamos duplicados en la paginación (importante en Joins ManyToMany)
            query.distinct(true);

            // 2. Hacemos JOIN con la lista de etiquetas
            // Asumo que en tu entidad HechoAgregacion la lista se llama "etiquetas"
            // Si se llama de otra forma (ej: "tags"), cambia "etiquetas" por el nombre correcto.
            Join<HechoAgregacion, EtiquetaA> etiquetasJoin = root.join("etiquetas");

            // 3. Comparamos el nombre de la etiqueta con el string del consenso
            // Asumo que en tu entidad Etiqueta el campo se llama "nombre" o "texto"
            return criteriaBuilder.equal(etiquetasJoin.get("nombre"), nombreMetodoConsenso);
        };
    }

    public static Specification<HechoAgregacion> conCategoria(String categoria) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("categoria"), categoria);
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

    /**
     * Crea una especificación para filtrar hechos asociados a un usuario específico.
     */
    public static Specification<HechoAgregacion> creadaPor(Long idUsuario) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("idUsuario"), idUsuario);
    }
}
