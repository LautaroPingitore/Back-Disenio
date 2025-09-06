package agregacion.models.entities;

import Z_deprecados.entities.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import estatica.models.entities.HechoEstatica;
import lombok.NoArgsConstructor;
import proxy.models.entities.HechoProxy;
import jakarta.persistence.*;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor @NoArgsConstructor
@Entity @Table(name = "hecho")
public class HechoAgregacion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_fuente", nullable = false)
    private Long idFuente;

    @Column(name = "titulo", unique = true, nullable = false, columnDefinition = "VARCHAR(64)")
    private String titulo;

    @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "categoria_id", nullable = false)
    private CategoriaA categoria;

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

    public void eliminarColeccion(Long id) { this.coleccionesEnLasQueEsta.remove(id); }
    public void eliminarHecho() {
        this.estaDisponible = false;
    }
    public void agregarEtiqueta(EtiquetaA etiqueta) {
        if(!this.etiquetas.contains(etiqueta)) {
            this.etiquetas.add(etiqueta);
        }
    }
    public void eliminarEtiqueta(EtiquetaA etiqueta) {
        this.etiquetas.remove(etiqueta);
    }

    public boolean estaCurado() {
        return this.etiquetas.stream().anyMatch(e -> e.getNombre().contains("Curacion"));
    }

//    public static HechoAgregacion fromDinamica(HechoDinamica hecho) {
//        return new Builder(
//                hecho.getId(),
//                hecho.getTitulo(),
//                hecho.getDescripcion(),
//                hecho.getCategoria(),
//                hecho.getFechaAcontecimiento(),
//                hecho.getFechaCarga(),
//                CargaOrigen.DINAMICA
//        )
//                .ciudad(hecho.getCiudad())
//                .etiquetas(hecho.getEtiquetas())
//                .multimedia(hecho.getMultimedia())
//                .build();
//    }

//    public static HechoAgregacion fromEstatica(HechoEstatica hecho) {
//        return new Builder(
//                hecho.getId(),
//                hecho.getTitulo(),
//                hecho.getDescripcion(),
//                hecho.getCategoria(),
//                hecho.getFechaAcontecimiento(),
//                hecho.getFechaCarga(),
//                hecho.getCargaOrigen()
//        )
//                .coordenadas(hecho.getCoordenadas())
//                .build();
//    }

//    public static HechoAgregacion fromProxy(HechoProxy hecho) {
//        return new Builder(
//                hecho.getId(),
//                hecho.getTitulo(),
//                hecho.getDescripcion(),
//                hecho.getCategoria(),
//                hecho.getFechaHecho(),
//                hecho.getFechaCarga(),
//                hecho.getCargaOrigen()
//        )
//                .fechaActualizacion(hecho.getFechaActualizacion())
//                .build();
//    }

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

        this.etiquetas = List.of();
        this.multimedia = builder.multimedia;
    }

    private static class Builder {
        // Obligatorios
        private Long idFuente;
        private String titulo;
        private String descripcion;
        private CategoriaA categoria;
        private Date fechaAcontecimiento;
        private Date fechaCarga;
        private CargaOrigen cargaOrigen;

        // Tiene que haber uno por lo menos
        private LugarA lugar;

        // Opcionales
        private List<MultimediaA> multimedia;
        private Date fechaActualizacion;

        public Builder(Long idFuente, String titulo, String descripcion, CategoriaA categoria, Date fechaAcontecimiento, Date fechaCarga, CargaOrigen cargaOrigen) {
            this.idFuente = idFuente;
            this.titulo = titulo;
            this.descripcion = descripcion;
            this.categoria = categoria;
            this.fechaAcontecimiento = fechaAcontecimiento;
            this.fechaCarga = fechaCarga;
            this.cargaOrigen = cargaOrigen;
        }

        public Builder lugar(LugarA lugar){
            this.lugar = lugar;
            return this;
        }

        public Builder multimedia(List<MultimediaA> multimedia) {
            this.multimedia = multimedia;
            return this;
        }

        public Builder fechaActualizacion(Date fechaActualizacion) {
            this.fechaActualizacion = fechaActualizacion;
            return this;
        }

        public HechoAgregacion build() {
            if(this.lugar == null) {
                throw new IllegalArgumentException("Debe especificar un lugar.");
            }
            return new HechoAgregacion(this);
        }
    }
}
