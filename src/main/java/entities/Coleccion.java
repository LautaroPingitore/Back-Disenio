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
    @Setter
    private List<FiltroHecho> filtros = new ArrayList<>();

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

    public void agregarHecho(Hecho hecho) { hechos.add(hecho);}

    public void eliminarHecho(Hecho hecho) { hechos.remove(hecho);}

    public Boolean cumpleTodosLosCriterios(Hecho hecho){ return criterios.stream().allMatch(c -> c.cumpleConElCriterio(hecho));}

    public Boolean cumpleTodosLosFiltros(Hecho hecho){ return filtros.stream().allMatch(f -> f.cumpleConFiltro(hecho));}

    public List<Hecho> filtrarHechos(){ return hechos.stream().filter(this::cumpleTodosLosFiltros).toList();}

    public List<Hecho> hechosQueCumplenCriterios(){ return hechos.stream().filter(this::cumpleTodosLosCriterios).toList();}

}
