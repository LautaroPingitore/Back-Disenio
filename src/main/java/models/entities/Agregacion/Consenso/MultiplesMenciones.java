package models.entities.Agregacion.Consenso;

import models.entities.Agregacion.Coleccion;
import models.entities.Agregacion.HechoAgregacion;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public class MultiplesMenciones extends ConsensoBasico {

    @Override
    protected void metodoVerificacion(List<HechoAgregacion> lista, Coleccion coleccion) {
        if (lista.size() >= 2) {
            lista.forEach(h -> h.setEstaConsensuado(true));
        }
    }

    @Override
    public String getString() {
        return "Multiples Menciones";
    }
}

//public class MultiplesMenciones implements Consenso {
//    @Override
//    public void consensuarColeccion(Coleccion coleccion) {
//        var hechos = coleccion.getHechosDisponibles();
//        coleccion.reiniciarConsenso();
//
//        for (HechoAgregacion hecho : hechos) {
//            if(hecho.getEstaConsensuado()) continue; //verifica si ya está consensuado
//            String titulo = hecho.getTitulo();
//
//            List<HechoAgregacion> hechosMismoTitulo = coleccion.getHechosPorTitulo(titulo);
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
//                    hecho.setEstaConsensuado(true); //asigno que el hecho actual está consensuado
//                    h.setEstaConsensuado(true);
//                }
//            }
//        }
//    }
//
//    @Override
//    public String getString() {
//        return "Multiples Menciones";
//    }
//}