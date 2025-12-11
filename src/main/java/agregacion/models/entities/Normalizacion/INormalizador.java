package agregacion.models.entities.Normalizacion;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

public interface INormalizador {
    String normalizar(String string, Map<String,String> cache);
    String limpiar(String input);
}
