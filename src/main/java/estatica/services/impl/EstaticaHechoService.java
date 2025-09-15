package estatica.services.impl;

import Z_deprecados.dto.output.PageOutputDTO;
import estatica.models.dto.input.SubscriptorInputDTO;
import estatica.models.entities.HechoEstatica;
import estatica.models.entities.ImportadorHechos.AdapterImportadorDeHechos;
import estatica.models.entities.pub_sub.SubscriptorE;
import estatica.models.repositories.IESubscriptorRepository;
import estatica.services.IEstaticaHechoService;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;


@Service
public class EstaticaHechoService implements IEstaticaHechoService {
    private Logger logger = Logger.getLogger(EstaticaHechoService.class.getName());

    // TODO: Ver si esta bien que estatica tenga una db, porque en el diagrama de arquitectura no tiene
    private IESubscriptorRepository subscriptorRepository;

    // TODO: El importador puede ser cambiado a una lista con todos los importadores
    private AdapterImportadorDeHechos importador;

    public EstaticaHechoService(IESubscriptorRepository subscriptorRepository, AdapterImportadorDeHechos importador) {
        this.subscriptorRepository = subscriptorRepository;
        this.importador = importador;
    }

    @Override
    public Mono<PageOutputDTO> importHechos(String link) {
            try {
                List<HechoEstatica> resultado = this.importador.importarHechos(link);

                // TODO: ForEach Subvscriptor, le mandas el resultado

                return Mono.just(new PageOutputDTO(
                        1,
                        10,
                        resultado.size(),
                        new ArrayList<>(resultado.subList(0, 9))
                ));

            }  catch (Exception e) {
                e.printStackTrace();
                return null;
            }
    }

    @Override
    public void notificar(List<HechoEstatica> h) {
        List<SubscriptorE> subs = this.subscriptorRepository.findAll();
        subs.forEach(s -> {
            WebClient webClient = WebClient.create(s.getUrl());
            webClient.post()
                    .header(s.getHeader(), s.getToken())
                    // TODO: Agregar un header personalizado para identificar el publicador o podes mandar la url del publicador
                    .header("PUBLISHER", "DinamicaHechoService")
                    .body(Mono.just(h), List.class)
                    .retrieve()
                    .bodyToMono(Void.class)
                    .doOnError(error -> logger.warning("Error notifying subscriber at " + s.getUrl() + ": " + error.getMessage()))
                    .subscribe();
        });
    }

    @Override
    public Mono<Boolean> suscribir(SubscriptorInputDTO input) {
        SubscriptorE s = new SubscriptorE();
        s.setUrl(input.getUrl());
        s.setHeader(input.getHeader());
        s.setToken(input.getToken());
        this.subscriptorRepository.save(s);
        return Mono.just(true);
    }

    @Override
    public Mono<Boolean> desuscribir(String url) {
        SubscriptorE s = this.subscriptorRepository.findByUrl(url);
        if (s != null) {
            this.subscriptorRepository.delete(s);
            return Mono.just(true);
        } else {
            return Mono.just(false);
        }
    }
}
