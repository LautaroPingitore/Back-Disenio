package dinamica.models.entities.pub_sub;

import dinamica.models.entities.HechoDinamica;
import reactor.core.publisher.Mono;

public interface Publicador {
    void notificar(HechoDinamica h);
    Mono<Boolean> suscribir(String url, String token);
    Mono<Boolean> desuscribir(String url);
}
