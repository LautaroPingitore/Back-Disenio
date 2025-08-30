package estatica.models.entities.ImportadorHechos;

import estatica.models.entities.HechoEstatica;

import java.util.List;

public interface AdapterImportadorDeHechos {
    public List<HechoEstatica> importarHechos(String path);
}
