package entities;

import entities.Criterios.CriterioDePertenencia;
import entities.Filtros.FiltroHecho;
import entities.Filtros.FiltroRespuesta;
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

    public List<Hecho> getHechosDisponibles() {
        return hechos.stream().filter(Hecho::getEstaDisponible).toList();
    }

    public void agregarCriterio(CriterioDePertenencia criterio) {
        criterios.add(criterio);
    }

    public void eliminarCriterio(CriterioDePertenencia criterio) {
        criterios.remove(criterio);
    }

    public void agregarHecho(Hecho hecho) {
        if(hecho.getEstaDisponible()) {
            hechos.add(hecho);
        }
    }

    public void eliminarHecho(Hecho hecho) { hechos.remove(hecho);}

    public Boolean cumpleTodosLosCriterios(Hecho hecho){
        return criterios.stream().allMatch(c -> c.cumpleConElCriterio(hecho));
    }

    public Boolean cumpleTodosLosFiltros(Hecho hecho, List<FiltroHecho> filtros){
        return filtros.stream().allMatch(f -> f.cumpleConFiltro(hecho));
    }

    public List<Hecho> filtrarHechos(List<FiltroHecho> filtros) {
        return hechos.stream().filter(h -> this.cumpleTodosLosFiltros(h, filtros)).toList();
    }

    public List<Hecho> hechosQueCumplenCriterios(){return hechos.stream().filter(this::cumpleTodosLosCriterios).toList();}

    public void refactorizarColeccion() {
        this.hechos = this.hechosQueCumplenCriterios();
    }

}
