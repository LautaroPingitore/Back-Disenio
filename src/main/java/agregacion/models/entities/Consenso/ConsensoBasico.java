package agregacion.models.entities.Consenso;

import agregacion.models.entities.HechoAgregacion;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.commons.text.similarity.JaroWinklerDistance;
import org.springframework.beans.factory.annotation.Value;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Getter @Setter
@NoArgsConstructor
@Entity @Table(name = "metodo_conseso")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_consenso", discriminatorType = DiscriminatorType.STRING)
public abstract class ConsensoBasico {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cant_fuentes")
    @Value("${metadata.fuentes}")
    protected Integer cantFuentes;

    public Map<String, List<HechoAgregacion>> consensuarHechos(List<HechoAgregacion> hechos) {
        List<HechoAgregacion> consensuados = new ArrayList<>();
        List<HechoAgregacion> consensosFallidos = new ArrayList<>();

        for(HechoAgregacion h: hechos) {
            if(consensuados.contains(h) || consensosFallidos.contains(h)) continue;

            var hechosSimilares = this.primerFiltrado(hechos, h);

            // HechosSimilares tiene una lista de hechos que tienen la misma categoria, fecha y localidad
            JaroWinklerDistance jaro = new JaroWinklerDistance();
            double UMBRAL = 0.85;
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