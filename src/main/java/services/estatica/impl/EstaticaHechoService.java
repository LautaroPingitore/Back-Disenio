package services.estatica.impl;

import models.dtos.output.HechoOutputDTO;
import models.dtos.output.PageOutputDTO;
import models.entities.Hecho;
import models.entities.Estatica.ImportadorHechos.AdapterImportadorDeHechos;
import models.entities.Estatica.ImportadorHechos.ImportadorHechosCSV;
import models.repositories.IHechosRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import services.estatica.IEstaticaHechoService;

import java.util.ArrayList;
import java.util.List;

@Profile("Estatica")
@Service
public class EstaticaHechoService implements IEstaticaHechoService {
    private IHechosRepository hechoRepository;
    // TODO: El importador puede ser cambiado a una lista con todos los importadores
    private AdapterImportadorDeHechos importador;

    public EstaticaHechoService(@Qualifier("estaticaHechoRepository") IHechosRepository hechoRepository) {
        this.hechoRepository = hechoRepository;
        this.importador = new ImportadorHechosCSV();
    }

    @Override
    public Mono<PageOutputDTO> importHechos(String link, String tipo) {
        //if(tipo == "csv") {
            try {
                List<Hecho> hechosImportados = this.importador.importarHechos(link);
                hechosImportados.forEach(this.hechoRepository::save);
        //}
                List<HechoOutputDTO> data = hechosImportados
                        .stream()
                        .map(HechoOutputDTO::toOutputDTO)
                        .toList();

                return Mono.just(new PageOutputDTO(
                        1,
                        10,
                        this.hechoRepository.coutAll(),
                        new ArrayList<>(data)
                ));

            }  catch (Exception e) {
                e.printStackTrace();
                return null;
            }
    }
}
