package models.entities.Dinamica;

import lombok.*;
import models.entities.Commons.Lugar;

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
    private List<String> multimedia;


    public SolicitudCambio(Builder builder) {
        this.idHecho = builder.idHecho;
        this.titulo = builder.titulo;
        this.descripcion = builder.descripcion;
        this.idCategoria = builder.idCategoria;
        this.lugar = builder.lugar;
        this.fechaAcontecimiento = builder.fechaAcontecimiento;
        this.idEtiquetas = Optional.ofNullable(builder.idEtiquetas).orElse(List.of());
        this.multimedia = Optional.ofNullable(builder.multimedia).orElse(List.of());
    }

    public static class Builder {
        private Long idHecho;
        private String titulo;
        private String descripcion;
        private Long idCategoria;
        private Lugar lugar;
        private String fechaAcontecimiento;
        private List<Long> idEtiquetas;
        private List<String> multimedia;

        public Builder(Long idHecho) {
            this.idHecho = idHecho;
        }

        public Builder(Long id, String titulo, String descripcion, Long idCategoria, Lugar lugar, String fechaAcontecimiento, List<Long> idEtiquetas, List<String> archivosMultimedia) {
            this.idHecho = id;
            this.titulo = titulo;
            this.descripcion = descripcion;
            this.idCategoria = idCategoria;
            this.lugar = lugar;
            this.fechaAcontecimiento = fechaAcontecimiento;
            this.idEtiquetas = idEtiquetas;
            this.multimedia = archivosMultimedia;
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

        public Builder multimedia(List<String> multimedia) {
            this.multimedia = multimedia;
            return this;
        }

        public SolicitudCambio build() {
            return new SolicitudCambio(this);
        }
    }

}
