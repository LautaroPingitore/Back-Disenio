package estatica.services.impl;

import Z_deprecados.dto.input.PageInputDTO;
import Z_deprecados.dto.output.PageOutputDTO;
import dinamica.models.dto.output.DinamicaHechoOutputDTO;
import estatica.models.dto.ResultadoImportacionDTO;
import estatica.models.dto.SetsImportDTO;
import estatica.models.dto.input.SubscriptorInputDTO;
import estatica.models.entities.*;
import estatica.models.entities.ImportadorHechos.AdapterImportadorDeHechos;
import estatica.models.entities.pub_sub.SubscriptorE;
import estatica.models.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import estatica.services.IEstaticaHechoService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import java.util.stream.Collectors;


@Service
public class EstaticaHechoService implements IEstaticaHechoService {
    private Logger logger = Logger.getLogger(EstaticaHechoService.class.getName());

    private IEstaticaHechoRepository hechoRepository;
    private IECategoriaRepository categoriaRepository;
    private IELugarRepository lugarRepository;
    private IELocalidadRepository localidadRepository;
    private IECiudadRepository ciudadRepository;
    private IEProvinciaRepository provinciaRepository;
    private IESubscriptorRepository subscriptorRepository;

    // TODO: El importador puede ser cambiado a una lista con todos los importadores
    private AdapterImportadorDeHechos importador;

    public EstaticaHechoService(Logger logger, IEstaticaHechoRepository hechoRepository, IECategoriaRepository categoriaRepository, IELugarRepository lugarRepository, IELocalidadRepository localidadRepository, IECiudadRepository ciudadRepository, IEProvinciaRepository provinciaRepository, IESubscriptorRepository subscriptorRepository, AdapterImportadorDeHechos importador) {
        this.logger = logger;
        this.hechoRepository = hechoRepository;
        this.categoriaRepository = categoriaRepository;
        this.lugarRepository = lugarRepository;
        this.localidadRepository = localidadRepository;
        this.ciudadRepository = ciudadRepository;
        this.provinciaRepository = provinciaRepository;
        this.subscriptorRepository = subscriptorRepository;
        this.importador = importador;
    }

    @Override
    public Mono<PageOutputDTO> importHechos(String link) {
            try {

                Set<String> nombreHechos = this.hechoRepository.findAll().stream()
                        .map(HechoEstatica::getTitulo)
                        .collect(Collectors.toSet());

                Map<String, CategoriaE> categorias = this.categoriaRepository.findAll().stream()
                        .collect(Collectors.toMap(CategoriaE::getNombre, categoria -> categoria, (a, b) -> a));

                Map<String, LocalidadE> localidades = this.localidadRepository.findAll().stream()
                        .collect(Collectors.toMap(LocalidadE::getNombre, localidad -> localidad, (a, b) -> a));

                Map<String, CiudadE> ciudades = this.ciudadRepository.findAll().stream()
                        .collect(Collectors.toMap(CiudadE::getNombre, ciudad -> ciudad, (a, b) -> a));

                Map<String, ProvinciaE> provincias = this.provinciaRepository.findAll().stream()
                        .collect(Collectors.toMap(ProvinciaE::getNombre, provincia -> provincia, (a, b) -> a));

                SetsImportDTO sets = new SetsImportDTO(nombreHechos, categorias, localidades, ciudades, provincias);

                ResultadoImportacionDTO resultado = this.importador.importarHechos(link, sets);

                this.categoriaRepository.saveAll(resultado.getCategoriaImport());
                this.lugarRepository.saveAll(resultado.getLugarImport());
                this.hechoRepository.saveAll(resultado.getHechosImport());

                return Mono.just(new PageOutputDTO(
                        1,
                        10,
                        (int) this.hechoRepository.count(),
                        new ArrayList<>(resultado.getHechosImport().subList(0, 9))
                ));

            }  catch (Exception e) {
                e.printStackTrace();
                return null;
            }
    }

    //todo: no se puede paginar con JPA
    @Override
    public Mono<PageOutputDTO> getAllHechos(PageInputDTO paginacion) {
//        return Mono.just(new PageOutputDTO(
//                paginacion.getPage(),
//                paginacion.getLimit(),
//                this.hechoRepository.count(),
//                new ArrayList<>(this.hechoRepository.getAllByPage(paginacion))
//        ));
        return Mono.empty();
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
