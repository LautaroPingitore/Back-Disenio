package estatica.services.impl;

import estatica.models.dto.output.EPageOutputDTO;
import estatica.models.dto.output.EstaticaHechoOutputDTO;
import estatica.models.entities.HechoEstatica;
import estatica.models.entities.ImportadorHechos.AdapterImportadorDeHechos;
import estatica.models.entities.Notificador;
import estatica.services.IEstaticaHechoService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;


@Service
public class EstaticaHechoService implements IEstaticaHechoService {
    private Logger logger = Logger.getLogger(EstaticaHechoService.class.getName());

    private AdapterImportadorDeHechos importador;

    public EstaticaHechoService(@Qualifier("importadorHechosCSV") AdapterImportadorDeHechos importador) {
        this.importador = importador;
    }

    @Override
    public EPageOutputDTO importHechos(Notificador notificador, MultipartFile file) {
            try {
                List<HechoEstatica> resultado = this.importador.importarHechos(file);
                List<EstaticaHechoOutputDTO> dtoResultado = resultado.stream()
                        .map(EstaticaHechoOutputDTO::toOutputDTO)
                        .toList();

                this.notificar(dtoResultado, notificador);

                return new EPageOutputDTO(
                        1,
                        10,
                        resultado.size(),
                        new ArrayList<>(dtoResultado.subList(0, 9))
                );
            }  catch (Exception e) {
                throw new RuntimeException("Error importing hechos", e);
            }
    }

    @Override
    public void cambiarImportador(AdapterImportadorDeHechos nuevoImportador) {
        this.importador = nuevoImportador;
    }

    private void notificar(List<EstaticaHechoOutputDTO> h, Notificador n) {
        WebClient webClient = WebClient.create(n.getUrl());
        webClient.post()
                .header(n.getHeader(), n.getToken())
                .body(Mono.just(h), List.class)
                .retrieve()
                .bodyToMono(Void.class)
                .doOnError(error -> logger.warning("Error notifying subscriber at " + n.getUrl() + ": " + error.getMessage()))
                .subscribe();
    }
}
