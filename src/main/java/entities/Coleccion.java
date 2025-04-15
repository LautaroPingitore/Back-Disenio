package entities;

import entities.Criterios.CriterioDePertenencia;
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
    private List <CriterioDePertenencia> criterios = new ArrayList<>();
    @Setter
    private List<FiltroRespuesta> filtroRespuestas = new ArrayList<>();

    public Coleccion(List<Hecho> hechos, String titulo, String descripcion) {
        this.hechos = hechos;
        this.titulo = titulo;
        this.descripcion = descripcion;
    }

    public List<Hecho> getHechosDisponibles() {
        return hechos.stream().filter(Hecho::getEstaDisponible).toList();
    }


    public void agregarFiltro(FiltroRespuesta filtro) {
        filtroRespuestas.add(filtro);
    }

    public void eliminarFiltro(FiltroRespuesta filtro) {
        filtroRespuestas.remove(filtro);
    }

    public void agregarCriterio(CriterioDePertenencia criterio) {
        criterios.add(criterio);
    }

    public void eliminarCriterio(CriterioDePertenencia criterio) {
        criterios.remove(criterio);
    }

    public void agregarHecho(Hecho hecho) { hechos.add(hecho);}

    public void eliminarHecho(Hecho hecho) { hechos.remove(hecho);}

    public Boolean cumpleTodosLosCriterios(Hecho hecho){

        for (CriterioDePertenencia criterio : criterios){
            if (!criterio.cumpleConElCriterio(hecho)) {
                return false;
            }
        }
        return true;
    }

}
