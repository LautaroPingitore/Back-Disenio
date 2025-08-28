package models.entities.Dinamica;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import models.entities.Commons.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
// CLASE 27/08 - Implementar luego en las demas
// @Entity @Table(name = "Hecho")
public class HechoDinamica {
    // Id Autoincremental de a uno
    // @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ------

    // @Column(name = "titulo", unique = true, nullable = false, columnDefinition = "VARCHAR", length = 64)
    private String titulo;


    private String descripcion;
    // @OneToOne
    private Categoria categoria;
    // @OneToOne
    private Ciudad ciudad;
    private Date fechaAcontecimiento;
    private Date fechaCarga;

    // Nombre del atributo de la otra clase
    // EAGER te guarda las tareas al momento
    // LAZY te obtiene solo las tareas cuando se las necesita, si no no se guardan
    // @OneToMany(mappedBy = "hecho", fetch = FetchType.EAGER)
    private List<EtiquetaHecho> etiquetasDB;

    private List<Etiqueta> etiquetas;

    private Usuario usuario;
    private Boolean usuarioAnonimo;
    private List<Multimedia> multimedia;
    private CargaOrigen cargaOrigen;

    private Boolean sePuedeModificar;

    public void agregarEtiqueta(Etiqueta etiqueta) {
        if (etiquetas == null) {
            etiquetas = new ArrayList<>();
        }
        etiquetas.add(etiqueta);
    }

    public void eliminarEtiqueta(Etiqueta etiqueta) {
        if (etiquetas != null) {
            etiquetas.remove(etiqueta);
        }
    }

    public HechoDinamica actualizarHecho(SolicitudCambio solicitudCambio) {
        if(solicitudCambio.getTitulo() != null) this.setTitulo(solicitudCambio.getTitulo());
        if(solicitudCambio.getDescripcion() != null) this.setDescripcion(solicitudCambio.getDescripcion());
        if(solicitudCambio.getCategoria() != null) this.setCategoria(solicitudCambio.getCategoria());
        if(solicitudCambio.getCiudad() != null) this.setCiudad(solicitudCambio.getCiudad());
        if(solicitudCambio.getFechaAcontecimiento() != null) this.setFechaAcontecimiento(solicitudCambio.getFechaAcontecimiento());
        if(solicitudCambio.getEtiquetas() != null) this.setEtiquetas(solicitudCambio.getEtiquetas());
        if(solicitudCambio.getMultimedia() != null) this.setMultimedia(solicitudCambio.getMultimedia());

        return this;
    }

    private HechoDinamica(Builder builder) {
        this.titulo = builder.titulo;
        this.descripcion = builder.descripcion;
        this.categoria = builder.categoria;
        this.ciudad = builder.ciudad;
        this.fechaAcontecimiento = builder.fechaAcontecimiento;
        this.fechaCarga = builder.fechaCarga;
        this.etiquetas = builder.etiquetas != null ? builder.etiquetas : new ArrayList<>();
        this.usuario = builder.usuario;
        this.multimedia = builder.multimedia != null ? builder.multimedia : new ArrayList<>();

        this.cargaOrigen = CargaOrigen.DINAMICA;
        this.usuarioAnonimo = builder.fueAnonimo;
        this.sePuedeModificar = !builder.fueAnonimo;
    }

    static public class Builder {
        // Obligatorios
        private String titulo;
        private String descripcion;
        private Categoria categoria;
        private Ciudad ciudad;
        private Date fechaAcontecimiento;
        private Date fechaCarga;

        // Opcionales
        private List<Etiqueta> etiquetas;
        private Usuario usuario;
        private List<Multimedia> multimedia;
        private Boolean fueAnonimo;

        public Builder(String titulo, String descripcion, Categoria categoria, Ciudad ciudad, Date fechaAcontecimiento, Date fechaCarga) {
            this.titulo = titulo;
            this.descripcion = descripcion;
            this.categoria = categoria;
            this.ciudad = ciudad;
            this.fechaAcontecimiento = fechaAcontecimiento;
            this.fechaCarga = fechaCarga;
            this.fueAnonimo = true;
        }

        public Builder etiquetas(List<Etiqueta> etiquetas) {
            this.etiquetas = etiquetas;
            return this;
        }

        public Builder usuario(Usuario usuario) {
            this.usuario = usuario;
            this.fueAnonimo = false;
            return this;
        }

        public Builder multimedia(List<Multimedia> multimedia) {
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
