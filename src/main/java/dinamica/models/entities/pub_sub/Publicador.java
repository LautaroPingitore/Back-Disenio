package dinamica.models.entities.pub_sub;

import dinamica.models.dto.input.SubscriptorInputDTO;
import dinamica.models.dto.output.DinamicaHechoOutputDTO;
import dinamica.models.entities.HechoDinamica;
import reactor.core.publisher.Mono;

public interface Publicador {
    boolean estaSuscripto(String url);
    void notificar(DinamicaHechoOutputDTO h, boolean nuevo);
    void suscribir(SubscriptorInputDTO input);
    void desuscribir(String url);
}
