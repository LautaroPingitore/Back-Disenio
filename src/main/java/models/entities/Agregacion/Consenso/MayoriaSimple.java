package models.entities.Agregacion.Consenso;

import models.entities.Agregacion.Coleccion;
import models.entities.Agregacion.HechoAgregacion;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

public class MayoriaSimple extends ConsensoBasico {
    @Override
    protected void metodoVerificacion(List<HechoAgregacion> lista, Coleccion coleccion) {
        if (lista.size() >= (int) Math.floor(coleccion.contarFuentes() / 2.0)) {
            lista.forEach(h -> h.setEstaConsensuado(true));
        }
    }

    @Override
    public String getString() {
        return "Mayoria Simple";
    }
}

//public class MayoriaSimple implements Consenso {
//
//    @Override
//    public void consensuarColeccion(Coleccion coleccion) {
//        coleccion.reiniciarConsenso();
//
//        var hechos = coleccion.getHechosDisponibles();
//
//        for (HechoAgregacion hecho : hechos) {
//            if(hecho.getEstaConsensuado()) continue; //verifica si ya está consensuado
//            String titulo = hecho.getTitulo();
//
//            List<HechoAgregacion> hechosMismoTitulo = coleccion.getHechosPorTitulo(titulo);
//
//            var listaHechosConsensuados = new ArrayList<HechoAgregacion>();
//            listaHechosConsensuados.add(hecho);
//
//            for (HechoAgregacion h : hechosMismoTitulo) {
//                if(h.getEstaConsensuado()) continue; //verifica si ya está consensuado el otro hecho
//
//                LocalDate fecha1 = hecho.getFechaAcontecimiento()
//                        .toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
//                LocalDate fecha2 = h.getFechaAcontecimiento()
//                        .toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
//
//                Boolean distintoHecho = !hecho.equals(h);
//                Boolean mismoTitulo = hecho.getTitulo().trim().equalsIgnoreCase(h.getTitulo().trim());
//                Boolean mismaFecha = fecha1.equals(fecha2);
//
//                // Si el hecho actual no tiene los mismos atributos que h
//                if (distintoHecho && mismoTitulo && mismaFecha
//                ) {
//                    listaHechosConsensuados.add(h); //si el hecho actual y h son iguales, los agrego a la lista de consensuados
//                }
//            }
//            // una vez que tengo la lista de hechos consensuados del mismo titulo y atributos,
//            // verifico si la cantidad de fuentes es mayor o igual a la mínima
//            if(listaHechosConsensuados.size() >= (int) Math.floor(coleccion.contarFuentes() / 2.0)) {
//                listaHechosConsensuados.forEach(h -> h.setEstaConsensuado(true));
//            }
//        }
//    }
//
//    @Override
//    public String getString() {
//        return "Mayoria Simple";
//    }
//}
