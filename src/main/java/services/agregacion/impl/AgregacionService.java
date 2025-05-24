package services.agregacion.impl;

import models.dtos.input.PageInputDTO;
import models.dtos.output.PageOutputDTO;
import reactor.core.publisher.Mono;
import services.agregacion.IAgregacionService;

public class AgregacionService implements IAgregacionService {
    @Override
    public Mono<PageOutputDTO> getColecciones(PageInputDTO pageInputDTO) {
        return null;
    }

    @Override
    public Mono<PageOutputDTO> getHechosColeccion(PageInputDTO pageInputDTO, String nombre) {
        return null;
    }
}
