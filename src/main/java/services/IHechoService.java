package services;

import models.dtos.input.FiltroInputDTO;
import models.dtos.input.HechoInputDTO;
import models.dtos.input.PageInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.dtos.output.PageOutputDTO;


public interface IHechoService {
    public HechoOutputDTO crear(HechoInputDTO hechoInputDTO);
    public void eliminarHecho(Long id);
    public PageOutputDTO getAllHechos(PageInputDTO paginacion, FiltroInputDTO filtro);
    public HechoOutputDTO updateHecho(HechoInputDTO hecho);
}