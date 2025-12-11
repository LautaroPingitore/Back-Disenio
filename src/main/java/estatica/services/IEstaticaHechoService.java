package estatica.services;

import estatica.models.dto.output.EPageOutputDTO;
import estatica.models.entities.ImportadorHechos.AdapterImportadorDeHechos;
import estatica.models.entities.Notificador;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Mono;

public interface IEstaticaHechoService {
    EPageOutputDTO importHechos(Notificador notificador, MultipartFile file);
    void cambiarImportador(AdapterImportadorDeHechos nuevoImportador);
}
