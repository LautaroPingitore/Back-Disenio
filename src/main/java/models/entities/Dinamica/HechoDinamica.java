package models.entities.Dinamica;

import lombok.Data;
import models.entities.Commons.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class HechoDinamica {
    private Long id;
    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Ciudad ciudad;
    private Date fechaAcontecimiento;
    private Date fechaCarga;
    private TipoHecho tipoHecho;
    private List<Etiqueta> etiquetas;
    private Usuario usuario;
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
        this.tipoHecho = builder.tipoHecho;
        this.etiquetas = builder.etiquetas != null ? builder.etiquetas : new ArrayList<>();
        this.usuario = builder.usuario;
        this.multimedia = builder.multimedia != null ? builder.multimedia : new ArrayList<>();

        this.cargaOrigen = CargaOrigen.DINAMICA;
        this.sePuedeModificar = true;
    }

    static public class Builder {
        // Obligatorios
        private String titulo;
        private String descripcion;
        private Categoria categoria;
        private Ciudad ciudad;
        private Date fechaAcontecimiento;
        private Date fechaCarga;
        private TipoHecho tipoHecho;

        // Opcionales
        private List<Etiqueta> etiquetas;
        private Usuario usuario;
        private List<Multimedia> multimedia;

        public Builder(String titulo, String descripcion, Categoria categoria, Ciudad ciudad, Date fechaAcontecimiento, Date fechaCarga, TipoHecho tipoHecho) {
            this.titulo = titulo;
            this.descripcion = descripcion;
            this.categoria = categoria;
            this.ciudad = ciudad;
            this.fechaAcontecimiento = fechaAcontecimiento;
            this.fechaCarga = fechaCarga;
            this.tipoHecho = tipoHecho;
        }

        public Builder etiquetas(List<Etiqueta> etiquetas) {
            this.etiquetas = etiquetas;
            return this;
        }
        public Builder usuario(Usuario usuario) {
            this.usuario = usuario;
            return this;
        }
        public Builder multimedia(List<Multimedia> multimedia) {
            this.multimedia = multimedia;
            return this;
        }

        public HechoDinamica build() {
            return new HechoDinamica(this);
        }
    }
}
