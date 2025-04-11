package entities;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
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

    public List<Hecho> getHechosNoEliminados() {
        for(Hecho h : hechos) {
            if(!h.getEstaEliminado()) {
                hechos.add(h);
            }
        }
        return hechos;
    }

    public boolean perteneceAlCriterio(Hecho hecho){
        return this.fechaDelHechoPerteneceAlCriterio(hecho.getFechaAcontecimiento()) &&
                hecho.getLugar().estaEnElMismoPais(this.criterio.getLugar()) &&
                hecho.getCategoria().equals(this.criterio.getCategoria());
    }


    private boolean fechaDelHechoPerteneceAlCriterio(LocalDate fecha) {

        return fecha.isBefore(this.criterio.getFechaFin()) && fecha.isAfter(this.criterio.getFechaInicio());
    }
}
