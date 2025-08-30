package agregacion.models.entities.Consenso;

import agregacion.models.entities.Coleccion;
import agregacion.models.entities.HechoAgregacion;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

public abstract class ConsensoBasico {
    public void consensuarColeccion(Coleccion coleccion) {
        coleccion.reiniciarConsenso();

        var hechos = coleccion.getHechosDisponibles();

        for(HechoAgregacion h : hechos) {
            if(h.getEstaConsensuado()) continue;

            List<HechoAgregacion> consensuados = this.hechosMismoTitulo(coleccion, h);
            for(HechoAgregacion h2 : consensuados) {
                if(h2.getEstaConsensuado()) continue;
                this.verificarYAgregar(consensuados, h, h2);
            }

            this.metodoVerificacion(consensuados, coleccion);
        }
    }

    protected List<HechoAgregacion> hechosMismoTitulo(Coleccion coleccion, HechoAgregacion hecho) {
        var hechosMismoTitulo = coleccion.getHechosPorTitulo(hecho.getTitulo());
        var listaHechosConsensuados = new ArrayList<HechoAgregacion>();
        listaHechosConsensuados.add(hecho);

        for(HechoAgregacion h : hechosMismoTitulo) {
            if(h.getEstaConsensuado()) continue;

            this.verificarYAgregar(listaHechosConsensuados, hecho, h);
        }

        return listaHechosConsensuados;
    }

    protected void verificarYAgregar(List<HechoAgregacion> lista, HechoAgregacion hechoBase, HechoAgregacion hechoMismoTitulo) {
        LocalDate fecha1 = hechoBase.getFechaAcontecimiento()
                .toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate fecha2 = hechoMismoTitulo.getFechaAcontecimiento()
                .toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

        Boolean distintoHecho = !hechoBase.equals(hechoMismoTitulo);
        Boolean mismoTitulo = hechoBase.getTitulo().trim().equalsIgnoreCase(hechoMismoTitulo.getTitulo().trim());
        Boolean mismaFecha = fecha1.equals(fecha2);

        // Si el hecho actual no tiene los mismos atributos que h
        if (distintoHecho && mismoTitulo && mismaFecha) {
            lista.add(hechoMismoTitulo); //si el hecho actual y h son iguales, los agrego a la lista de consensuados
        }
    }

    protected void metodoVerificacion(List<HechoAgregacion> lista, Coleccion coleccion) {
        lista.forEach(h -> h.setEstaConsensuado(true));
    }

    public String getString() {
        return "Basica";
    }
}
