package models.entities.Dinamica;

import lombok.*;
import models.entities.Commons.Lugar;
import models.entities.Commons.Multimedia;

import java.util.List;
import java.util.Optional;

@Data
public class SolicitudCambio {
    private Long id;
    private Long idHecho;
    private String titulo;
    private String descripcion;
    private Long idCategoria;
    private Lugar lugar;
    private String fechaAcontecimiento;
    private List<Long> idEtiquetas;
    private List<Multimedia> multimedia;

    private Boolean resuelta;

    private SolicitudCambio(Builder builder) {
        this.idHecho = builder.idHecho;
        this.titulo = builder.titulo;
        this.descripcion = builder.descripcion;
        this.idCategoria = builder.idCategoria;
        this.lugar = builder.lugar;
        this.fechaAcontecimiento = builder.fechaAcontecimiento;
        this.idEtiquetas = builder.idEtiquetas;
        this.multimedia = builder.multimedia;

        this.resuelta = false;
    }

    public static class Builder {
        private Long idHecho;
        private String titulo;
        private String descripcion;
        private Long idCategoria;
        private Lugar lugar;
        private String fechaAcontecimiento;
        private List<Long> idEtiquetas;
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

        public Builder idCategoria(Long idCategoria) {
            this.idCategoria = idCategoria;
            return this;
        }

        public Builder lugar(Lugar lugar) {
            this.lugar = lugar;
            return this;
        }

        public Builder fechaAcontecimiento(String fechaAcontecimiento) {
            this.fechaAcontecimiento = fechaAcontecimiento;
            return this;
        }

        public Builder idEtiquetas(List<Long> idEtiquetas) {
            this.idEtiquetas = idEtiquetas;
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
