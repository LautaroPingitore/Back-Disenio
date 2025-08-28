package models.entities.Dinamica;
import jakarta.persistence.*;
import lombok.*;
import models.entities.Commons.*;
import models.entities.Dinamica.clasesComunes.CategoriaD;
import models.entities.Dinamica.clasesComunes.CiudadD;
import models.entities.Dinamica.clasesComunes.EtiquetaD;
import models.entities.Dinamica.clasesComunes.MultimediaD;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Entity @Table(name = "hecho")
public class HechoDinamica {
    // Id Autoincremental de a uno
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ------

    @Column(name = "titulo", unique = true, nullable = false, columnDefinition = "VARCHAR", length = 64)
    private String titulo;

    @Column(name = "descripcion", nullable = false, length = 512)
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "categoria_id", nullable = false)
    private CategoriaD categoria;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "ciudad_id", nullable = false)
    private CiudadD ciudad;

    @Column(name = "fecha_hecho", nullable = false)
    private Date fechaAcontecimiento;

    @Column(name = "fecha_creacion", updatable = false, nullable = false)
    private Date fechaCarga;

    // Nombre del atributo de la otra clase
    // EAGER te guarda las tareas al momento
    // LAZY te obtiene solo las tareas cuando se las necesita, si no no se guardan
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "etiqueta_hecho",
            joinColumns = @JoinColumn(name = "hecho_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "etiqueta_id", referencedColumnName = "id")
    )
    private List<EtiquetaD> etiquetas;

    @ManyToOne(fetch = FetchType.LAZY)
    private Usuario usuario;

    @Column(name = "subido_anonimo")
    private Boolean usuarioAnonimo;

    @ElementCollection
    @CollectionTable(name = "multimedia_hecho", joinColumns = @JoinColumn(name = "hecho_id"))
    private List<MultimediaD> multimedia;

    @Column(name = "modificable")
    private Boolean sePuedeModificar;

//    private List<Etiqueta> etiquetas;

//    public void agregarEtiqueta(Etiqueta etiqueta) {
//        if (etiquetas == null) {
//            etiquetas = new ArrayList<>();
//        }
//        etiquetas.add(etiqueta);
//    }
//
//    public void eliminarEtiqueta(Etiqueta etiqueta) {
//        if (etiquetas != null) {
//            etiquetas.remove(etiqueta);
//        }
//    }

//    public HechoDinamica actualizarHecho(SolicitudCambio solicitudCambio) {
//        if(solicitudCambio.getTitulo() != null) this.setTitulo(solicitudCambio.getTitulo());
//        if(solicitudCambio.getDescripcion() != null) this.setDescripcion(solicitudCambio.getDescripcion());
//        if(solicitudCambio.getCategoria() != null) this.setCategoria(solicitudCambio.getCategoria());
//        if(solicitudCambio.getCiudad() != null) this.setCiudad(solicitudCambio.getCiudad());
//        if(solicitudCambio.getFechaAcontecimiento() != null) this.setFechaAcontecimiento(solicitudCambio.getFechaAcontecimiento());
//        if(solicitudCambio.getEtiquetas() != null) this.setEtiquetas(solicitudCambio.getEtiquetas());
//        if(solicitudCambio.getMultimedia() != null) this.setMultimedia(solicitudCambio.getMultimedia());
//
//        return this;
//    }
//
//    private HechoDinamica(Builder builder) {
//        this.titulo = builder.titulo;
//        this.descripcion = builder.descripcion;
//        this.categoria = builder.categoria;
//        this.ciudad = builder.ciudad;
//        this.fechaAcontecimiento = builder.fechaAcontecimiento;
//        this.fechaCarga = builder.fechaCarga;
//        this.etiquetas = builder.etiquetas != null ? builder.etiquetas : new ArrayList<>();
//        this.usuario = builder.usuario;
//        this.multimedia = builder.multimedia != null ? builder.multimedia : new ArrayList<>();
//
//        this.usuarioAnonimo = builder.fueAnonimo;
//        this.sePuedeModificar = !builder.fueAnonimo;
//    }
//
//    static public class Builder {
//        // Obligatorios
//        private String titulo;
//        private String descripcion;
//        private Categoria categoria;
//        private Ciudad ciudad;
//        private Date fechaAcontecimiento;
//        private Date fechaCarga;
//
//        // Opcionales
//        private List<Etiqueta> etiquetas;
//        private Usuario usuario;
//        private List<Multimedia> multimedia;
//        private Boolean fueAnonimo;
//
//        public Builder(String titulo, String descripcion, Categoria categoria, Ciudad ciudad, Date fechaAcontecimiento, Date fechaCarga) {
//            this.titulo = titulo;
//            this.descripcion = descripcion;
//            this.categoria = categoria;
//            this.ciudad = ciudad;
//            this.fechaAcontecimiento = fechaAcontecimiento;
//            this.fechaCarga = fechaCarga;
//            this.fueAnonimo = true;
//        }
//
//        public Builder etiquetas(List<Etiqueta> etiquetas) {
//            this.etiquetas = etiquetas;
//            return this;
//        }
//
//        public Builder usuario(Usuario usuario) {
//            this.usuario = usuario;
//            this.fueAnonimo = false;
//            return this;
//        }
//
//        public Builder multimedia(List<Multimedia> multimedia) {
//            this.multimedia = multimedia;
//            return this;
//        }
//
//        public Builder esAnonimo(Boolean esAnonimo) {
//            this.fueAnonimo = esAnonimo;
//            return this;
//        }
//
//        public HechoDinamica build() {
//            return new HechoDinamica(this);
//        }
//    }
}
