package models.entities.Agregacion;

import lombok.Data;
import models.entities.Agregacion.Consenso.Consenso;
import models.entities.Agregacion.Consenso.ConsensoBasico;
import models.entities.Agregacion.Criterios.CriterioDePertenencia;
import models.entities.Commons.CargaOrigen;

import java.util.ArrayList;
import java.util.List;

@Data
public class Coleccion {
    private String id;
    private String titulo;
    private String descripcion;
    private List<CargaOrigen> fuentes;
    private List<HechoAgregacion> hechos;
    private List<CriterioDePertenencia> criterios;
    private ConsensoBasico metodoConsenso;
    private Boolean eliminado;

    public Boolean estaEnColeccion(Long id) {
        return this.hechos.stream().anyMatch(h -> h.getId().equals(id));
    }

    public List<HechoAgregacion> getHechosDisponibles() {
        return hechos.stream()
                .filter(HechoAgregacion::getEstaDisponible)
                .toList();
    }

    public void agregarCriterio(CriterioDePertenencia criterio) {
        criterios.add(criterio);
    }

    public void eliminarCriterio(CriterioDePertenencia criterio) {
        criterios.remove(criterio);
    }

    public void agregarHecho(HechoAgregacion hecho) {
        if (hechos == null) {
            hechos = new ArrayList<>();
        }

        if (hecho.getEstaDisponible()) {
            hechos.add(hecho);
        }
    }

    public void eliminarHecho(Long idHecho) {
        hechos.stream()
                .filter(h -> h.getId().equals(idHecho))
                .findFirst().ifPresent(hecho -> hecho.setEstaDisponible(false));
    }

    public Boolean cumpleTodosLosCriterios(HechoAgregacion hecho) {
        return criterios.stream().allMatch(c -> c.cumpleConElCriterio(hecho));
    }

    public List<HechoAgregacion> hechosQueCumplenCriterios() {
        return hechos.stream()
                .filter(hechoAgregacion -> this.fuentes.contains(hechoAgregacion.getCargaOrigen()))
                .filter(this::cumpleTodosLosCriterios)
                .distinct()
                .toList();
    }

    public void refactorizarHechosQueCumplenCriterios() {
        this.setHechos(new ArrayList<>(this.hechosQueCumplenCriterios()));
    }

    public List<HechoAgregacion> getHechosPorTitulo(String titulo) {
        return hechos.stream()
                .filter(h -> h.getEstaDisponible() && h.getTitulo().equalsIgnoreCase(titulo))
                .toList();
    }

    public void consensuar() {
        this.getMetodoConsenso().consensuarColeccion(this);
    }

    public void reiniciarConsenso() {
        for (HechoAgregacion hecho : hechos) {
            hecho.setEstaConsensuado(false);
        }
    }

    public Integer contarFuentes() {
        return this.getFuentes().size();
    }

    private Coleccion(Builder builder) {
        this.titulo = builder.titulo;
        this.descripcion = builder.descripcion;
        this.fuentes = builder.fuentes;
        this.hechos = builder.hechos != null ? builder.hechos : new ArrayList<>();
        this.criterios = builder.criterios != null ? builder.criterios : new ArrayList<>();
        this.metodoConsenso = builder.metodoConsenso;
        this.eliminado = false;
    }

    public static class Builder {
        // Obligatorios
        private final String titulo;
        private final String descripcion;
        private final List<CargaOrigen> fuentes;

        // Opcional
        private List<HechoAgregacion> hechos;
        private List<CriterioDePertenencia> criterios;
        private ConsensoBasico metodoConsenso;

        public Builder(String titulo, String descripcion, List<CargaOrigen> fuentes) {
            this.titulo = titulo;
            this.descripcion = descripcion;
            this.fuentes = fuentes;
        }

        public Builder hechos(List<HechoAgregacion> hechos) {
            this.hechos = hechos;
            return this;
        }

        public Builder criterios(List<CriterioDePertenencia> criterios) {
            this.criterios = criterios;
            return this;
        }

        public Builder metodoConsenso(ConsensoBasico metodoConsenso) {
            this.metodoConsenso = metodoConsenso;
            return this;
        }

        public Coleccion build() {
            return new Coleccion(this);
        }
    }
}