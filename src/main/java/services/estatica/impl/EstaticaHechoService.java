package services.estatica.impl;

import models.dtos.input.PageInputDTO;
import models.dtos.output.PageOutputDTO;
import models.dtos.output.estatica.EstaticaHechoOutputDTO;
import models.entities.Agregacion.HechoAgregacion;
import models.entities.Estatica.HechoEstatica;
import models.entities.Estatica.ImportadorHechos.AdapterImportadorDeHechos;
import models.entities.Estatica.ImportadorHechos.ImportadorHechosCSV;
import models.repositories.agregacion.IAgregacionHechoRepository;
import models.repositories.estatica.IEstaticaHechoRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import services.estatica.IEstaticaHechoService;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Profile("Estatica")
@Service
public class EstaticaHechoService implements IEstaticaHechoService {
    private Logger logger = Logger.getLogger(EstaticaHechoService.class.getName());

    private IEstaticaHechoRepository hechoRepository;
    private IAgregacionHechoRepository agregacionHechoRepository;

    // TODO: El importador puede ser cambiado a una lista con todos los importadores
    private AdapterImportadorDeHechos importador;

    public EstaticaHechoService(IEstaticaHechoRepository hechoRepository, IAgregacionHechoRepository agregacionHechoRepository) {
        this.hechoRepository = hechoRepository;
        this.agregacionHechoRepository = agregacionHechoRepository;
        this.importador = new ImportadorHechosCSV();
    }

    @Override
    public Mono<PageOutputDTO> importHechos(String link) {
            try {
                List<HechoEstatica> hechosImportados = this.importador.importarHechos(link);
                hechosImportados.forEach(h -> {
                    var hechoEsxistente = this.hechoRepository.getByTitulo(h.getTitulo());
                    if(hechoEsxistente != null) {
                        logger.warning("Hecho con título '" + h.getTitulo() + "' ya existe. No se va a guardar");
                    } else {
                        var hechoConId = this.hechoRepository.save(h);
                        this.agregacionHechoRepository.save(HechoAgregacion.fromEstatica(hechoConId));
                    }
                });

                List<EstaticaHechoOutputDTO> data = hechosImportados
                        .stream()
                        .map(EstaticaHechoOutputDTO::toOutputDTO)
                        .toList();

                return Mono.just(new PageOutputDTO(
                        1,
                        10,
                        this.hechoRepository.countAll(),
                        new ArrayList<>(data)
                ));

            }  catch (Exception e) {
                e.printStackTrace();
                return null;
            }
    }

    @Override
    public Mono<PageOutputDTO> getAllHechos(PageInputDTO paginacion) {
        return Mono.just(new PageOutputDTO(
                paginacion.getPage(),
                paginacion.getLimit(),
                this.hechoRepository.countAll(),
                new ArrayList<>(this.hechoRepository.getAllByPage(paginacion))
        ));
    }
}
