package estatica.services;

import estatica.models.dto.output.EPageOutputDTO;
import estatica.models.entities.Notificador;
import reactor.core.publisher.Mono;

public interface IEstaticaHechoService {
    public Mono<EPageOutputDTO> importHechos(Notificador notificador, String link);
}
