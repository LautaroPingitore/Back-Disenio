package estatica.models.entities.pub_sub;

import estatica.models.dto.input.SubscriptorInputDTO;
import estatica.models.entities.HechoEstatica;
import reactor.core.publisher.Mono;

import java.util.List;

public interface PublicadorE {
    void notificar(List<HechoEstatica> h);
    Mono<Boolean> suscribir(SubscriptorInputDTO input);
    Mono<Boolean> desuscribir(String url);
}
