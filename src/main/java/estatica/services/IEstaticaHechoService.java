package estatica.services;

import estatica.models.dto.output.EPageOutputDTO;
import estatica.models.entities.ImportadorHechos.AdapterImportadorDeHechos;
import estatica.models.entities.Notificador;
import reactor.core.publisher.Mono;

public interface IEstaticaHechoService {
    Mono<EPageOutputDTO> importHechos(Notificador notificador, String link);
    void cambiarImportador(AdapterImportadorDeHechos nuevoImportador);
}
