package estatica.models.entities.ImportadorHechos;

import estatica.models.dto.ResultadoImportacionDTO;
import estatica.models.dto.SetsImportDTO;
import estatica.models.entities.HechoEstatica;

import java.util.List;

public interface AdapterImportadorDeHechos {
    public ResultadoImportacionDTO importarHechos(String path, SetsImportDTO sets);
}
