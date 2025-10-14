package dinamica.models.entities.pub_sub;

import dinamica.models.dto.input.SubscriptorInputDTO;
import dinamica.models.entities.HechoDinamica;
import reactor.core.publisher.Mono;

public interface Publicador {
    void notificar(HechoDinamica h, boolean nuevo);
    void suscribir(SubscriptorInputDTO input);
    void desuscribir(String url);
}
