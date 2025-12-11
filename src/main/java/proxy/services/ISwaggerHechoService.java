package proxy.services;

import proxy.models.dto.input.PPageInputDTO;
import proxy.models.dto.output.PPageOutputDTO;
import proxy.models.dto.output.SwaggerHechoOutputDTO;
import proxy.models.entities.Notificador;
import reactor.core.publisher.Mono;

public interface ISwaggerHechoService {
    Mono<PPageOutputDTO> getAllHechos(PPageInputDTO p, String token);
    Mono<SwaggerHechoOutputDTO> getHechoById(Long id, String token);
    Mono<Void> actualizarHechos(String token, String fechaFiltro, Notificador n);

    void guardarHechos(PPageInputDTO p, String token, Notificador n);
}
