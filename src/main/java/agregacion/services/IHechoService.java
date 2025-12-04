package agregacion.services;

import agregacion.models.dto.input.FiltroInputDTO;
import agregacion.models.dto.input.hechosInput.HechoDinamicaInputDTO;
import agregacion.models.dto.input.hechosInput.HechoEstaticaInputDTO;
import agregacion.models.dto.input.hechosInput.HechoProxyInputDTO;
import agregacion.models.dto.output.HechoAgregacionOutputDTO;
import agregacion.models.dto.output.PageOutputDTO;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IHechoService {
    HechoAgregacionOutputDTO getHechoById(Long id);
    PageOutputDTO getHechos(Pageable paginacion, FiltroInputDTO filtroDTO);
    PageOutputDTO getHechosDestacados(Pageable paginacion);
    void crearHechoDinamica(HechoDinamicaInputDTO hecho);
    void crearHechosEstatica(List<HechoEstaticaInputDTO> hechos);
    void crearHechosProxy(List<HechoProxyInputDTO> hechos);
    Mono<Void> consensuarHechos();

    // Para estadisticas
    List<HechoAgregacionOutputDTO> getAll();

    // Para tests
    Boolean hayProxys();
    Boolean hayEstaticas();
}
