package dinamica.models.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.List;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Entity @Table(name = "solicitud_cambio")
public class SolicitudCambio {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "hecho_id", nullable = false)
    private HechoDinamica hecho;

    @Column(name = "nuevo_titulo")
    private String titulo;

    @Column(name = "nueva_descripcion")
    private String descripcion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "nueva_categoria")
    private CategoriaD categoria;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "nuevo_lugar")
    private LugarD lugar;

    @Column(name = "nueva_fecha_hecho")
    private Date fechaAcontecimiento;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "etiqueta_solicitud",
            joinColumns = @JoinColumn(name = "solicitud_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "etiqueta_id", referencedColumnName = "id")
    )
    private List<EtiquetaD> etiquetas;

    @ElementCollection
    @CollectionTable(name = "multimedia_solicitud", joinColumns = @JoinColumn(name = "solicitud_id"))
    private List<MultimediaD> multimedia;

    @Column(name = "resuelta")
    private Boolean resuelta;

    public SolicitudCambio(Builder b) {
        this.hecho = b.hecho;
        this.titulo = b.titulo;
        this.descripcion = b.descripcion;
        this.categoria = b.categoria;
        this.lugar = b.lugar;
        this.fechaAcontecimiento = b.fechaAcontecimiento;
        this.etiquetas = b.etiquetas;
        this.multimedia = b.multimedia;
        this.resuelta = b.resuelta;
    }

    static public class Builder {
        // Obligatorios
        private HechoDinamica hecho;

        // Opcionales
        private String titulo = null;
        private String descripcion = null;
        private CategoriaD categoria = null;
        private LugarD lugar = null;
        private Date fechaAcontecimiento = null;
        private List<EtiquetaD> etiquetas = List.of();
        private List<MultimediaD> multimedia = List.of();

        // Base
        private Boolean resuelta = false;

        public Builder(HechoDinamica hecho) {
            this.hecho = hecho;
        }

        public Builder titulo(String titulo) {
            if(titulo == null || titulo.isBlank()) return this;
            this.titulo = titulo;
            return this;
        }

        public Builder descripcion(String descripcion) {
            if(descripcion == null || descripcion.isBlank()) return this;
            this.descripcion = descripcion;
            return this;
        }

        public Builder categoria(CategoriaD categoria) {
            if(categoria == null) return this;
            this.categoria = categoria;
            return this;
        }

        public Builder lugar(LugarD lugar) {
            if(lugar == null) return this;
            this.lugar = lugar;
            return this;
        }

        public Builder fechaAcontecimiento(Date fechaAcontecimiento) {
            if(fechaAcontecimiento == null) return this;
            this.fechaAcontecimiento = fechaAcontecimiento;
            return this;
        }

        public Builder etiquetas(List<EtiquetaD> etiquetas) {
            if(etiquetas == null || etiquetas.isEmpty()) return this;
            this.etiquetas = etiquetas;
            return this;
        }

        public Builder multimedia(List<MultimediaD> multimedia) {
            if(multimedia == null || multimedia.isEmpty()) return this;
            this.multimedia = multimedia;
            return this;
        }

        public SolicitudCambio build() {
            return new SolicitudCambio(this);
        }
    }
}
