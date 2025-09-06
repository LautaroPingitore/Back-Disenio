package agregacion.models.entities.Consenso;

import agregacion.models.entities.HechoAgregacion;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public abstract class ConsensoBasico {
    protected Integer cantFuentes;

    public ConsensoBasico(Integer cantFuentes) {
        this.cantFuentes = cantFuentes;
    }

    public Map<String, List<HechoAgregacion>> consensuarHechos(List<HechoAgregacion> hechos) {
        List<HechoAgregacion> consensuados = new ArrayList<>();
        List<HechoAgregacion> consensosFallidos = new ArrayList<>();

        for(HechoAgregacion h: hechos) {
            if(consensuados.contains(h) || consensosFallidos.contains(h)) continue;

            var hechosSimilares = this.primerFiltrado(hechos, h);

            // HechosSimilares tiene una lista de hechos que tienen la misma categoria, fecha y localidad
            // TODO: Implementar una libreria o algoritmo mas robusto para comparar los titulos
            hechosSimilares = hechosSimilares.stream().filter(hc -> hc.getTitulo().trim().equalsIgnoreCase(h.getTitulo().trim())).collect(Collectors.toList());

            if(this.metodoVerificacion(hechosSimilares)) {
                consensuados.addAll(hechosSimilares);
            } else {
                consensosFallidos.addAll(hechosSimilares);
            }
        }

        Map<String, List<HechoAgregacion>> mapaConsenso = Map.of();
        mapaConsenso.put("Consensuados", consensuados);
        mapaConsenso.put("Fallidos", consensosFallidos);

        return mapaConsenso;
    }

    protected List<HechoAgregacion> primerFiltrado(List<HechoAgregacion> hechos, HechoAgregacion hecho) {
        var hechosSimilares = hechos.stream().filter(hc -> hc.getCategoria().equals(hecho.getCategoria())).toList();
        hechosSimilares = hechosSimilares.stream().filter(hc -> hc.getFechaAcontecimiento().equals(hecho.getFechaAcontecimiento())).toList();
        hechosSimilares = hechosSimilares.stream().filter(hc -> hc.getLugar().getLocalidad().equals(hecho.getLugar().getLocalidad())).toList();

        // HechosSimilares tiene una lista de hechos que tienen la misma categoria, fecha y localidad
        return hechosSimilares;
    }

    protected Boolean metodoVerificacion(List<HechoAgregacion> lista) {
        return true;
    }

    public String getString() {
        return "Curacion Basica";
    }
}