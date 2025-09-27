package proxy.services;

import proxy.models.dto.input.PPageInputDTO;
import proxy.models.dto.output.PPageOutputDTO;
import proxy.models.dto.output.SwaggerHechoOutputDTO;
import proxy.models.entities.Notificador;
import reactor.core.publisher.Mono;

public interface ISwaggerHechoService {
    public Mono<PPageOutputDTO> getAllHechos(PPageInputDTO p, String token);
    public Mono<SwaggerHechoOutputDTO> getHechoById(Long id, String token);
    public Mono<Void> actualizarHechos(String token, String fechaFiltro, Notificador n);

    public Mono<Void> guardarHechos(PPageInputDTO p, String token, Notificador n);
}
