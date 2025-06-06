package models.entities;

import lombok.*;
import models.entities.Agregacion.SolicitudEliminacion;
import models.entities.Commons.CargaOrigen;
import models.entities.Commons.Categoria;
import models.entities.Commons.Etiqueta;
import models.entities.Commons.Lugar;
import models.entities.Dinamica.Usuario;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
public class Hecho {
    // Se necesitan pasar en el Builder
    private Long id;
    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Lugar lugar;
    private LocalDate fechaAcontecimiento;
    private CargaOrigen cargaOrigen;

    // Se generan automaticamente
    private LocalDate fechaCarga;
    private List<SolicitudEliminacion> solicitudesEliminacion;
    private Boolean estaDisponible;
    private Boolean estaEnColeccion;

    // Se van cargando manualmente
    private List<Etiqueta> etiquetas;

    // Opcionales
    private List<String> multimedia;
    private Usuario usuario;

    // Para Edicion
    private Boolean sePuedeEditar;

    private Hecho(Builder builder) {
        this.titulo = builder.titulo;
        this.descripcion = builder.descripcion;
        this.lugar = builder.lugar;
        this.fechaAcontecimiento = builder.fechaAcontecimiento;
        this.cargaOrigen = builder.cargaOrigen;
        this.categoria = builder.categoria;

        this.multimedia = builder.multimedia != null ? builder.multimedia : new ArrayList<>();
        this.usuario = builder.usuario;

        this.fechaCarga = LocalDate.now();
        this.solicitudesEliminacion = new ArrayList<>();
        this.estaDisponible = true;
        this.estaEnColeccion = false;
        this.etiquetas = new ArrayList<>();

        this.sePuedeEditar = true;
    }

    public Boolean aceptaArchivosMultimedia() {
        return this.multimedia != null;
    }

    public void agregarSolicitudEliminacion(SolicitudEliminacion solicitud) {
        this.solicitudesEliminacion.add(solicitud);
    }

    public void eliminarSolicitudEliminacion(SolicitudEliminacion solicitud) {
        this.solicitudesEliminacion.remove(solicitud);
    }

    public void eliminarHecho() {
        this.estaDisponible = false;
    }
    
    public void agregarEtiqueta(Etiqueta etiqueta) {
        this.etiquetas.add(etiqueta);
    }

    public void eliminarEtiqueta(Etiqueta etiqueta) {
        this.etiquetas.remove(etiqueta);
    }

    public static class Builder {
        // Obligatorios
        private final String titulo;
        private final String descripcion;
        private final Categoria categoria;
        private final Lugar lugar;
        private final LocalDate fechaAcontecimiento;
        private final CargaOrigen cargaOrigen;

        // Opcionales
        private List<String> multimedia;
        private Usuario usuario;

        public Builder(String titulo, String descripcion, Categoria categoria, Lugar lugar, LocalDate fechaAcontecimiento, CargaOrigen cargaOrigen) {
            this.titulo = titulo;
            this.descripcion = descripcion;
            this.categoria = categoria;
            this.lugar = lugar;
            this.fechaAcontecimiento = fechaAcontecimiento;
            this.cargaOrigen = cargaOrigen;

        }

        public Builder multimedia(List<String> multimedia) {
            this.multimedia = multimedia;
            return this;
        }

        public Builder usuario(Usuario usuario) {
            this.usuario = usuario;
            return this;
        }

        public Hecho build() {
            return new Hecho(this);
        }
    }
}

