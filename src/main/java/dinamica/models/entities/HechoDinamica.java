package dinamica.models.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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

    @Column(name = "titulo", unique = true, nullable = false, columnDefinition = "VARCHAR(64)")
    private String titulo;

    @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "categoria_id", nullable = false)
    private CategoriaD categoria;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "lugar_id", nullable = false)
    private LugarD lugar;

    @Column(name = "fecha_hecho", nullable = false)
    private Date fechaAcontecimiento;

    @Column(name = "fecha_creacion", updatable = false, nullable = false)
    private Date fechaCarga;

    @ManyToOne(fetch = FetchType.LAZY)
    private Usuario usuario;

    @Column(name = "subido_anonimo")
    private Boolean usuarioAnonimo;

    @ElementCollection
    @CollectionTable(name = "multimedia_hecho", joinColumns = @JoinColumn(name = "hecho_id"))
    private List<MultimediaD> multimedia;

    @Column(name = "modificable")
    private Boolean sePuedeModificar;

    public HechoDinamica actualizarHecho(SolicitudCambio solicitudCambio) {
        if(solicitudCambio.getTitulo() != null) this.setTitulo(solicitudCambio.getTitulo());
        if(solicitudCambio.getDescripcion() != null) this.setDescripcion(solicitudCambio.getDescripcion());
        if(solicitudCambio.getCategoria() != null) this.setCategoria(solicitudCambio.getCategoria());
        if(solicitudCambio.getLugar() != null) this.setLugar(solicitudCambio.getLugar());
        if(solicitudCambio.getFechaAcontecimiento() != null) this.setFechaAcontecimiento(solicitudCambio.getFechaAcontecimiento());
        if(solicitudCambio.getMultimedia() != null) this.setMultimedia(solicitudCambio.getMultimedia());

        return this;
    }

    private HechoDinamica(Builder builder) {
        this.titulo = builder.titulo;
        this.descripcion = builder.descripcion;
        this.categoria = builder.categoria;
        this.lugar = builder.lugar;
        this.fechaAcontecimiento = builder.fechaAcontecimiento;
        this.fechaCarga = builder.fechaCarga;

        this.usuario = builder.usuario;
        this.multimedia = builder.multimedia;
        this.usuarioAnonimo = builder.fueAnonimo;

        this.sePuedeModificar = this.usuario != null && !this.usuarioAnonimo;
    }

    static public class Builder {
        // Obligatorios
        private String titulo;
        private String descripcion;
        private CategoriaD categoria;
        private LugarD lugar;
        private Date fechaAcontecimiento;
        private Date fechaCarga = new Date();

        // Opcionales
        private Usuario usuario = null;
        private List<MultimediaD> multimedia = List.of();
        private Boolean fueAnonimo = false;

        public Builder(String titulo, String descripcion, CategoriaD categoria, LugarD lugar, Date fechaAcontecimiento) {
            this.titulo = titulo;
            this.descripcion = descripcion;
            this.categoria = categoria;
            this.lugar = lugar;
            this.fechaAcontecimiento = fechaAcontecimiento;
        }

        public Builder usuario(Usuario usuario) {
            if(usuario == null) return this;
            this.usuario = usuario;
            this.fueAnonimo = false;
            return this;
        }

        public Builder multimedia(List<MultimediaD> multimedia) {
            if(multimedia == null || multimedia.isEmpty()) return this;
            this.multimedia = multimedia;
            return this;
        }

        public Builder esAnonimo(Boolean esAnonimo) {
            this.fueAnonimo = esAnonimo;
            return this;
        }

        public HechoDinamica build() {
            return new HechoDinamica(this);
        }
    }
}
