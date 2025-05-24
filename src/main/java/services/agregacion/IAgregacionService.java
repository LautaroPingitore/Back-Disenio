package services.agregacion;

import models.dtos.input.PageInputDTO;
import models.dtos.output.PageOutputDTO;
import reactor.core.publisher.Mono;

public interface IAgregacionService {
    public Mono<PageOutputDTO> getColecciones(PageInputDTO pageInputDTO);
    public Mono<PageOutputDTO> getHechosColeccion(PageInputDTO pageInputDTO, String nombre);
}
