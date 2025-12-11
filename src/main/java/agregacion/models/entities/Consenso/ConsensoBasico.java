package agregacion.models.entities.Consenso;

import agregacion.models.entities.HechoAgregacion;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.commons.text.similarity.JaroWinklerDistance;
import org.apache.commons.text.similarity.JaroWinklerSimilarity;
import org.springframework.beans.factory.annotation.Value;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Getter @Setter
@NoArgsConstructor
@Entity @Table(name = "metodo_conseso")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_consenso", discriminatorType = DiscriminatorType.STRING)
public abstract class ConsensoBasico {
    @Id
    private Long id;

    @Column(name = "cant_fuentes")
    protected Integer cantFuentes;

    public Map<String, List<HechoAgregacion>> consensuarHechos(List<HechoAgregacion> hechos, Integer cantFuentes) {
        if(this.cantFuentes == null) this.setCantFuentes(cantFuentes);
        List<HechoAgregacion> consensuados = new ArrayList<>();
        List<HechoAgregacion> consensosFallidos = new ArrayList<>();

        System.out.println("Iniciando proceso de consenso con " + hechos.size() + " hechos y umbral de " + this.cantFuentes + " fuentes.");

        for(HechoAgregacion h: hechos) {
            if(consensuados.contains(h) || consensosFallidos.contains(h)) continue;

            var hechosSimilares = this.primerFiltrado(hechos, h);

            // HechosSimilares tiene una lista de hechos que tienen la misma categoria, fecha y localidad
            JaroWinklerSimilarity jaro = new JaroWinklerSimilarity();
            double UMBRAL = 0.65;
            hechosSimilares = hechosSimilares.stream()
                    .filter(hc -> {
                        String t1 = hc.getTitulo().trim().toLowerCase();
                        String t2 = h.getTitulo().trim().toLowerCase();
                        double score = jaro.apply(t1, t2);
                        return score >= UMBRAL;
                    })
                    .collect(Collectors.toList());

            if(this.metodoVerificacion(hechosSimilares)) {
                consensuados.addAll(hechosSimilares);
            } else {
                consensosFallidos.addAll(hechosSimilares);
            }
        }

        Map<String, List<HechoAgregacion>> mapaConsenso = new HashMap<>();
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