package estatica.models.entities.ImportadorHechos;

import estatica.models.entities.HechoEstatica;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Component
public interface AdapterImportadorDeHechos {
    List<HechoEstatica> importarHechos(MultipartFile file);
}
