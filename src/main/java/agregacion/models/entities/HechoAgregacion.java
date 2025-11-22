package agregacion.models.entities;

import agregacion.models.entities.Consenso.ModoNavegacion;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;


import java.util.ArrayList;
import java.sql.Date;
import java.util.List;

@Data
@AllArgsConstructor @NoArgsConstructor
@Entity @Table(name = "hecho")
public class HechoAgregacion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_fuente", nullable = false)
    private Long idFuente;

    @Column(name = "titulo", unique = true, nullable = false, columnDefinition = "VARCHAR(256)")
    private String titulo;

    @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "categoria", nullable = false)
    private String categoria;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "lugar_id", nullable = false)
    private LugarA lugar;

    @Column(name = "fecha_hecho", nullable = false)
    private Date fechaAcontecimiento;

    @Column(name = "fecha_creacion", updatable = false, nullable = false)
    private Date fechaCarga;

    @Column(name = "fecha_actualizacion", updatable = false, nullable = false)
    private Date fechaActualizacion;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "etiqueta_hecho",
            joinColumns = @JoinColumn(name = "hecho_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "etiqueta_id", referencedColumnName = "id")
    )
    private List<EtiquetaA> etiquetas;

    @ElementCollection
    @CollectionTable(name = "multimedia_hecho", joinColumns = @JoinColumn(name = "hecho_id"))
    private List<MultimediaA> multimedia;

    @Column(name = "id_usuario")
    private Long idUsuario;

    @Column(name = "anonimo")
    private Boolean anonimo;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "carga_origen", nullable = false)
    private CargaOrigen cargaOrigen;

    @Column(name = "esta_disponible")
    private Boolean estaDisponible = true;

    @ManyToMany(mappedBy = "hechos", fetch = FetchType.LAZY)
    private List<Coleccion> coleccionesEnLasQueEsta = new ArrayList<>();

    public void agregarColeccion(Coleccion coleccion) {
        if(coleccion != null) {
            this.coleccionesEnLasQueEsta.add(coleccion);
        }
    }

    public void eliminarColeccion(String id) {
        this.coleccionesEnLasQueEsta.removeIf(c -> c.getId().equals(id));
    }

    public void eliminarHecho() {
        this.estaDisponible = false;
    }

    public Boolean agregarEtiqueta(EtiquetaA etiqueta) {
        if(!this.etiquetas.contains(etiqueta)) {
            this.etiquetas.add(etiqueta);
            return true;
        }
        return false;
    }
    public Boolean eliminarEtiqueta(EtiquetaA etiqueta) {
        if(!this.etiquetas.contains(etiqueta)) {
            this.etiquetas.remove(etiqueta);
            return true;
        }
        return false;
    }

    public boolean estaCurado(String nombreModoCuracion) {
        return this.etiquetas.stream().anyMatch(e -> e.getNombre().equals(nombreModoCuracion));
    }

    private HechoAgregacion(Builder builder) {
        this.idFuente = builder.idFuente;
        this.titulo = builder.titulo;
        this.descripcion = builder.descripcion;
        this.categoria = builder.categoria;
        this.fechaAcontecimiento = builder.fechaAcontecimiento;
        this.fechaCarga = builder.fechaCarga;
        this.cargaOrigen = builder.cargaOrigen;

        this.lugar = builder.lugar;
        this.fechaActualizacion = builder.fechaActualizacion;

        this.etiquetas = new ArrayList<>();
        this.multimedia = builder.multimedia;
        this.idUsuario = builder.idUsuario;
        this.anonimo = true;
    }

    public static class Builder {
        // Obligatorios
        private Long idFuente;
        private String titulo;
        private String descripcion;
        private String categoria;
        private LugarA lugar;
        private Date fechaAcontecimiento;
        private Date fechaCarga;
        private CargaOrigen cargaOrigen;

        // Opcionales
        private List<MultimediaA> multimedia = List.of();
        private Date fechaActualizacion = null;
        private Long idUsuario = null;

        public Builder(Long idFuente, String titulo, String descripcion, String categoria, LugarA lugar,Date fechaAcontecimiento, Date fechaCarga, CargaOrigen cargaOrigen) {
            this.idFuente = idFuente;
            this.titulo = titulo;
            this.descripcion = descripcion;
            this.categoria = categoria;
            this.lugar = lugar;
            this.fechaAcontecimiento = fechaAcontecimiento;
            this.fechaCarga = fechaCarga;
            this.cargaOrigen = cargaOrigen;
        }

        public Builder multimedia(List<MultimediaA> multimedia) {
            this.multimedia = multimedia;
            return this;
        }

        public Builder fechaActualizacion(Date fechaActualizacion) {
            this.fechaActualizacion = fechaActualizacion;
            return this;
        }

        public Builder idUsuario(Long  idUsuario) {
            this.idUsuario = idUsuario;
            return this;
        }

        public HechoAgregacion build() {
            return new HechoAgregacion(this);
        }
    }
}
