package agregacion.services;

import agregacion.models.dto.input.hechosInput.HechoDinamicaInputDTO;
import agregacion.models.dto.input.hechosInput.HechoEstaticaInputDTO;
import agregacion.models.dto.input.hechosInput.HechoProxyInputDTO;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IHechoService {
    void crearHechoDinamica(HechoDinamicaInputDTO hecho);
    void crearHechosEstatica(List<HechoEstaticaInputDTO> hechos);
    void crearHechosProxy(List<HechoProxyInputDTO> hechos);
    Mono<Void> consensuarHechos();
}
