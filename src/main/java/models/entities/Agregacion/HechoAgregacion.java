package models.entities.Agregacion;

import lombok.Data;
import models.entities.Commons.*;
import models.entities.Dinamica.HechoDinamica;
import models.entities.Estatica.HechoEstatica;
import models.entities.Hecho;
import models.entities.Proxy.HechoProxy;

import java.util.Date;
import java.util.List;

@Data
public class HechoAgregacion {
    private Long id;
    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Coordenadas coordenadas;
    private Ciudad ciudad;
    private Date fechaAcontecimiento;
    private Date fechaCarga;
    private TipoHecho tipoHecho;
    private List<Etiqueta> etiquetas;
    private List<Multimedia> multimedia;
    private CargaOrigen cargaOrigen;

    private Boolean estaDisponible = true;
    private Boolean estaEnColeccion = false;

    public void eliminarHecho() {
        this.estaDisponible = false;
    }

    public static HechoAgregacion fromDinamica(HechoDinamica hecho) {
        return new Builder(
                hecho.getTitulo(),
                hecho.getDescripcion(),
                hecho.getCategoria(),
                hecho.getFechaAcontecimiento(),
                hecho.getFechaCarga(),
                hecho.getTipoHecho(),
                hecho.getCargaOrigen()
        )
                .lugar(hecho.getLugar())
                .etiquetas(hecho.getEtiquetas())
                .multimedia(hecho.getMultimedia())
                .build();
    }

    public static HechoAgregacion fromEstatica(HechoEstatica hecho) {
        return new Builder(
                hecho.getTitulo(),
                hecho.getDescripcion(),
                hecho.getCategoria(),
                hecho.getFechaAcontecimiento(),
                hecho.getFechaCarga(),
                hecho.getTipoHecho(),
                hecho.getCargaOrigen()
        )
                .coordenadas(hecho.getCoordenadas())
                .build();
    }

    public static HechoAgregacion fromProxy(HechoProxy hecho) {
        return new Builder(
                hecho.getTitulo(),
                hecho.getDescripcion(),
                hecho.getCategoria(),
                hecho.getFechaHecho(),
                hecho.getFechaCarga(),
                hecho.getTipoHecho(),
                hecho.getCargaOrigen()
        )
                .coordenadas(hecho.getCoordenadas())
                .build();
    }

    private HechoAgregacion(Builder builder) {
        this.titulo = builder.titulo;
        this.descripcion = builder.descripcion;
        this.categoria = builder.categoria;
        this.fechaAcontecimiento = builder.fechaAcontecimiento;
        this.fechaCarga = builder.fechaCarga;
        this.tipoHecho = builder.tipoHecho;
        this.cargaOrigen = builder.cargaOrigen;

        this.coordenadas = builder.coordenadas != null ? builder.coordenadas : null;
        this.ciudad = builder.ciudad != null ? builder.ciudad : null;

        this.etiquetas = builder.etiquetas != null ? builder.etiquetas : List.of();
        this.multimedia = builder.multimedia != null ? builder.multimedia : List.of();
    }

    private static class Builder {
        // Obligatorios
        private String titulo;
        private String descripcion;
        private Categoria categoria;
        private Date fechaAcontecimiento;
        private Date fechaCarga;
        private TipoHecho  tipoHecho;
        private CargaOrigen cargaOrigen;

        // Tiene que haber uno por lo menos
        private Coordenadas coordenadas;
        private Ciudad ciudad;

        // Opcionales
        private List<Etiqueta> etiquetas;
        private List<Multimedia> multimedia;

        public Builder(String titulo, String descripcion, Categoria categoria, Date fechaAcontecimiento, Date fechaCarga, TipoHecho tipoHecho, CargaOrigen cargaOrigen) {
            this.titulo = titulo;
            this.descripcion = descripcion;
            this.categoria = categoria;
            this.fechaAcontecimiento = fechaAcontecimiento;
            this.fechaCarga = fechaCarga;
            this.tipoHecho = tipoHecho;
            this.cargaOrigen = cargaOrigen;
        }

        public Builder coordenadas(Coordenadas coordenadas) {
            this.coordenadas = coordenadas;
            return this;
        }

        public Builder lugar(Ciudad ciudad) {
            this.ciudad = ciudad;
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

        public HechoAgregacion build() {
            if(this.ciudad == null && this.coordenadas == null) {
                throw new IllegalArgumentException("Debe especificar al menos una coordenada o una ciudad.");
            }
            return new HechoAgregacion(this);
        }
    }
}
