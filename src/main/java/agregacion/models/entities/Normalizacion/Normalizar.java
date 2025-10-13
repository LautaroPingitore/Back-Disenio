package agregacion.models.entities.Normalizacion;

import org.springframework.stereotype.Component;

import java.text.Normalizer;
import java.util.List;
import java.util.Map;

@Component
public class Normalizar implements INormalizador {
    @Override
    public String normalizar(String string, Map<String,String> cache) {
        String stringLimpio = limpiar(string);

        return cache.get(stringLimpio);

    }

    @Override
    public String limpiar(String input) {
        String sinTildes = Normalizer.normalize(input, Normalizer.Form.NFD)
                .replaceAll("[\\p{InCombiningDiacriticalMarks}]", "");
        String limpio = sinTildes.replaceAll("[.,]", "").toLowerCase();
        return limpio.trim();
    }
}