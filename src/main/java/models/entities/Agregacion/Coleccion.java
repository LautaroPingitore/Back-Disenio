package models.entities.Agregacion;

import lombok.Data;
import models.entities.Agregacion.Criterios.CriterioDePertenencia;
import models.entities.Hecho;

import java.util.ArrayList;
import java.util.List;

@Data
public class Coleccion {
    private String id;
    private List<Hecho> hechos;
    private String titulo;
    private String descripcion;
    private List<CriterioDePertenencia> criterios;

    private Coleccion(Builder builder) {
        this.titulo = builder.titulo;
        this.descripcion = builder.descripcion;
        this.hechos = builder.hechos != null ? builder.hechos : new ArrayList<>();
        this.criterios = builder.criterios != null ? builder.criterios : new ArrayList<>();
    }

    public List<Hecho> getHechosDisponibles() {return hechos.stream().filter(Hecho::getEstaDisponible).toList();}

    public void agregarCriterio(CriterioDePertenencia criterio) {
        criterios.add(criterio);
    }

    public void eliminarCriterio(CriterioDePertenencia criterio) {
        criterios.remove(criterio);
    }

    public void agregarHecho(Hecho hecho) {
        if(hecho.getEstaDisponible()) {
            hechos.add(hecho);
        } else {
            throw new IllegalArgumentException("El hecho no se puede agregar ya que no esta disponible");
        }
    }

    public void eliminarHecho(Hecho hecho) { hechos.remove(hecho);}

    public Boolean cumpleTodosLosCriterios(Hecho hecho){
        return criterios.stream().allMatch(c -> c.cumpleConElCriterio(hecho));
    }

    public List<Hecho> hechosQueCumplenCriterios(){return hechos.stream().filter(this::cumpleTodosLosCriterios).toList();}

    public void refactorizarHechosQueCumplenCriterios() {
        this.hechos = this.hechosQueCumplenCriterios();
    }

    public static class Builder {
        // Obligatorios
        private final String titulo;
        private final String descripcion;

        // Opcional
        private List<Hecho> hechos;
        private List<CriterioDePertenencia> criterios;

        public Builder(String titulo, String descripcion) {
            this.titulo = titulo;
            this.descripcion = descripcion;
        }

        public Builder hechos(List<Hecho> hechos) {
            this.hechos = hechos;
            return this;
        }

        public Builder criterios(List<CriterioDePertenencia> criterios) {
            this.criterios = criterios;
            return this;
        }

        public Coleccion build() {
            return new Coleccion(this);
        }
    }
}
