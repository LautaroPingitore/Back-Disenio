package models.entities.Agregacion;

import lombok.Data;
import models.entities.Commons.*;
import models.entities.Dinamica.HechoDinamica;
import models.entities.Estatica.HechoEstatica;
import models.entities.Proxy.HechoProxy;
import org.springframework.context.annotation.Profile;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class HechoAgregacion {
    private Long id;
    private Long idFuente;
    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Coordenadas coordenadas;
    private Ciudad ciudad;
    private Date fechaAcontecimiento;
    private Date fechaCarga;
    private Date fechaActualizacion;
    private List<Etiqueta> etiquetas;
    private List<Multimedia> multimedia;
    private CargaOrigen cargaOrigen;

    private Boolean estaDisponible = true;
    private List<String> coleccionesEnLasQueEsta = new ArrayList<>();
    private Boolean estaConsensuado = false;

    public void agregarColeccion(String id) {
        if(id != null && !id.trim().isEmpty()) {
            this.coleccionesEnLasQueEsta.add(id);
        }
    }

    public void eliminarColeccion(String id) { this.coleccionesEnLasQueEsta.remove(id); }
    public void eliminarHecho() {
        this.estaDisponible = false;
    }

//    public static HechoAgregacion fromDinamica(HechoDinamica hecho) {
//        return new Builder(
//                hecho.getId(),
//                hecho.getTitulo(),
//                hecho.getDescripcion(),
//                hecho.getCategoria(),
//                hecho.getFechaAcontecimiento(),
//                hecho.getFechaCarga(),
//                CargaOrigen.DINAMICA
//        )
//                .ciudad(hecho.getCiudad())
//                .etiquetas(hecho.getEtiquetas())
//                .multimedia(hecho.getMultimedia())
//                .build();
//    }

    public static HechoAgregacion fromEstatica(HechoEstatica hecho) {
        return new Builder(
                hecho.getId(),
                hecho.getTitulo(),
                hecho.getDescripcion(),
                hecho.getCategoria(),
                hecho.getFechaAcontecimiento(),
                hecho.getFechaCarga(),
                hecho.getCargaOrigen()
        )
                .coordenadas(hecho.getCoordenadas())
                .build();
    }

    public static HechoAgregacion fromProxy(HechoProxy hecho) {
        return new Builder(
                hecho.getId(),
                hecho.getTitulo(),
                hecho.getDescripcion(),
                hecho.getCategoria(),
                hecho.getFechaHecho(),
                hecho.getFechaCarga(),
                hecho.getCargaOrigen()
        )
                .coordenadas(hecho.getCoordenadas())
                .fechaActualizacion(hecho.getFechaActualizacion())
                .build();
    }

    private HechoAgregacion(Builder builder) {
        this.idFuente = builder.idFuente;
        this.titulo = builder.titulo;
        this.descripcion = builder.descripcion;
        this.categoria = builder.categoria;
        this.fechaAcontecimiento = builder.fechaAcontecimiento;
        this.fechaCarga = builder.fechaCarga;
        this.cargaOrigen = builder.cargaOrigen;

        this.coordenadas = builder.coordenadas;
        this.ciudad = builder.ciudad;
        this.fechaActualizacion = builder.fechaActualizacion;

        this.etiquetas = builder.etiquetas;
        this.multimedia = builder.multimedia;
    }

    private static class Builder {
        // Obligatorios
        private Long idFuente;
        private String titulo;
        private String descripcion;
        private Categoria categoria;
        private Date fechaAcontecimiento;
        private Date fechaCarga;
        private CargaOrigen cargaOrigen;

        // Tiene que haber uno por lo menos
        private Coordenadas coordenadas;
        private Ciudad ciudad;

        // Opcionales
        private List<Etiqueta> etiquetas;
        private List<Multimedia> multimedia;
        private Date fechaActualizacion;

        public Builder(Long idFuente, String titulo, String descripcion, Categoria categoria, Date fechaAcontecimiento, Date fechaCarga, CargaOrigen cargaOrigen) {
            this.idFuente = idFuente;
            this.titulo = titulo;
            this.descripcion = descripcion;
            this.categoria = categoria;
            this.fechaAcontecimiento = fechaAcontecimiento;
            this.fechaCarga = fechaCarga;
            this.cargaOrigen = cargaOrigen;
        }

        public Builder coordenadas(Coordenadas coordenadas) {
            this.coordenadas = coordenadas;
            return this;
        }

        public Builder ciudad(Ciudad ciudad) {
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

        public Builder fechaActualizacion(Date fechaActualizacion) {
            this.fechaActualizacion = fechaActualizacion;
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
