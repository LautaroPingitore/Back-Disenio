package models.entities.Dinamica;

import lombok.*;
import models.entities.Commons.*;

import java.util.Date;
import java.util.List;

@Data
public class SolicitudCambio {
    private Long id;
    private Long idHecho;
    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Ciudad ciudad;
    private Date fechaAcontecimiento;
    private List<Etiqueta> etiquetas;
    private List<Multimedia> multimedia;

    private Boolean resuelta;

    private SolicitudCambio(Builder builder) {
        this.idHecho = builder.idHecho;
        this.titulo = builder.titulo;
        this.descripcion = builder.descripcion;
        this.categoria = builder.categoria;
        this.ciudad = builder.ciudad;
        this.fechaAcontecimiento = builder.fechaAcontecimiento;
        this.etiquetas = builder.etiquetas;
        this.multimedia = builder.multimedia;

        this.resuelta = false;
    }

    public static class Builder {
        private Long idHecho;
        private String titulo;
        private String descripcion;
        private Categoria categoria;
        private Ciudad ciudad;
        private Date fechaAcontecimiento;
        private List<Etiqueta> etiquetas;
        private List<Multimedia> multimedia;

        public Builder(Long idHecho) {
            this.idHecho = idHecho;
        }

        public Builder titulo(String titulo) {
            this.titulo = titulo;
            return this;
        }

        public Builder descripcion(String descripcion) {
            this.descripcion = descripcion;
            return this;
        }

        public Builder categoria(Categoria categoria) {
            this.categoria = categoria;
            return this;
        }

        public Builder ciudad(Ciudad ciudad) {
            this.ciudad = ciudad;
            return this;
        }

        public Builder fechaAcontecimiento(Date fechaAcontecimiento) {
            this.fechaAcontecimiento = fechaAcontecimiento;
            return this;
        }

        public Builder etiquetas(List<Etiqueta> etiquetas) {
            this.etiquetas = etiquetas;
            return this;
        }

        public Builder multimedia(List<Multimedia> multimedia) {
            this.multimedia = multimedia;
            return this;
        }

        public SolicitudCambio build() {
            return new SolicitudCambio(this);
        }
    }

}
