package entities;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Coleccion {

    private List<Hecho> hechos;
    @Setter
    private String titulo;
    @Setter
    private String descripcion;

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
}
