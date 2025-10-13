package estatica.models.entities.ImportadorHechos;

import estatica.models.entities.HechoEstatica;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface AdapterImportadorDeHechos {
    List<HechoEstatica> importarHechos(String path);
}
