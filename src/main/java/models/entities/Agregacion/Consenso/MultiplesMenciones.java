package models.entities.Agregacion.Consenso;

import models.entities.Agregacion.Coleccion;
import models.entities.Agregacion.HechoAgregacion;

import java.util.List;

public class MultiplesMenciones implements Consenso {
    @Override
    public void consensuarColeccion(Coleccion coleccion) {
        var hechos = coleccion.getHechosDisponibles();
        coleccion.reiniciarConsenso();

        for (HechoAgregacion hecho : hechos) {
            if(hecho.getEstaConsensuado()) continue; //verifica si ya está consensuado
            String titulo = hecho.getTitulo();

            List<HechoAgregacion> hechosMismoTitulo = coleccion.getHechosPorTitulo(titulo);

            for (HechoAgregacion h : hechosMismoTitulo) {
                if(h.getEstaConsensuado()) continue; //verifica si ya está consensuado el otro hecho

                // Si el hecho actual no tiene los mismos atributos que h
                if (!hecho.equals(h) &&
                        hecho.getCategoria().getNombre().equals(h.getCategoria().getNombre())
                        && hecho.getFechaAcontecimiento().equals(h.getFechaAcontecimiento())
                ) {
                    hecho.setEstaConsensuado(true); //asigno que el hecho actual está consensuado
                    h.setEstaConsensuado(true);
                }
            }
        }
    }

    @Override
    public String getString() {
        return "Multiples Menciones";
    }
}