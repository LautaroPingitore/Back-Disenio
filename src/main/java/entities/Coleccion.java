package entities;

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
    private CriterioDePertenencia criterio;

    public Coleccion(List<Hecho> hechos, String titulo, String descripcion) {
        this.hechos = hechos;
        this.titulo = titulo;
        this.descripcion = descripcion;
    }

    public List<Hecho> getHechos() {
        for(Hecho h : hechos) {
            if(!h.getEstaEliminado()) {
                hechos.add(h);
            }
        }
        return hechos;
    }

//    public boolean perteneceAlCriterio(Hecho hecho){
//        if(hecho.getFechaAcontecimiento() )
//    }
}
