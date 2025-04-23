package entities;

import entities.Criterios.CriterioDePertenencia;
import entities.Filtros.FiltroHecho;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Coleccion {
    private List<Hecho> hechos = new ArrayList<>();
    @Setter
    private String titulo;
    @Setter
    private String descripcion;
    @Setter
    private List<CriterioDePertenencia> criterios = new ArrayList<>();


    public Coleccion(List<Hecho> hechos, String titulo, String descripcion) {
        this.hechos = hechos;
        this.titulo = titulo;
        this.descripcion = descripcion;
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

    public Boolean cumpleTodosLosFiltros(Hecho hecho, List<FiltroHecho> filtros){
        return filtros.stream().allMatch(f -> f.cumpleConElFiltro(hecho));
    }

    public List<Hecho> filtrarHechos(List<FiltroHecho> filtros) {
        // TODO filtrar hechos disponibles
        return hechos.stream().filter(h -> this.cumpleTodosLosFiltros(h, filtros)).toList();
    }

    public List<Hecho> hechosQueCumplenCriterios(){return hechos.stream().filter(this::cumpleTodosLosCriterios).toList();}

    public void refactorizarHechosQueCumplenCriterios() {
        this.hechos = this.hechosQueCumplenCriterios();
    }

}
