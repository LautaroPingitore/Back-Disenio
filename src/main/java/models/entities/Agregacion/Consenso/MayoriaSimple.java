package models.entities.Agregacion.Consenso;

import models.entities.Agregacion.Coleccion;
import models.entities.Agregacion.HechoAgregacion;

import java.util.ArrayList;
import java.util.List;

public class MayoriaSimple implements Consenso {
    private Integer cantidadFuentesMinima;

    @Override
    public void consensuarColeccion(Coleccion coleccion) {
        coleccion.reiniciarConsenso();
        this.setearCantidadFuentes(coleccion);

        var hechos = coleccion.getHechosDisponibles();

        for (HechoAgregacion hecho : hechos) {
            if(hecho.getEstaConsensuado()) continue; //verifica si ya está consensuado
            String titulo = hecho.getTitulo();

            List<HechoAgregacion> hechosMismoTitulo = coleccion.getHechosPorTitulo(titulo);

            var listaHechosConsensuados = new ArrayList<HechoAgregacion>();
            listaHechosConsensuados.add(hecho);

            for (HechoAgregacion h : hechosMismoTitulo) {
                if(h.getEstaConsensuado()) continue; //verifica si ya está consensuado el otro hecho

                // Si el hecho actual no tiene los mismos atributos que h
                if (!hecho.equals(h) &&
                        hecho.getCategoria().getNombre().equals(h.getCategoria().getNombre())
                        && hecho.getFechaAcontecimiento().equals(h.getFechaAcontecimiento())
                ) {
                    listaHechosConsensuados.add(h); //si el hecho actual y h son iguales, los agrego a la lista de consensuados
                }
            }
            // una vez que tengo la lista de hechos consensuados del mismo titulo y atributos,
            // verifico si la cantidad de fuentes es mayor o igual a la mínima
            if(listaHechosConsensuados.size() >= cantidadFuentesMinima) {
                listaHechosConsensuados.forEach(h -> h.setEstaConsensuado(true));
            }
        }
    }

    private void setearCantidadFuentes(Coleccion coleccion) {
        long totalFuentes = coleccion.getHechosDisponibles().stream()
                .map(HechoAgregacion::getCargaOrigen)
                .distinct()
                .count();
        this.cantidadFuentesMinima = (int) Math.floor(totalFuentes / 2.0);
    }
}
