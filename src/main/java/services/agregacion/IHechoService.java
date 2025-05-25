package services.agregacion;

import models.dtos.input.FiltroInputDTO;
import models.dtos.input.HechoInputDTO;
import models.dtos.input.PageInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.dtos.output.PageOutputDTO;


public interface IHechoService {
    public HechoOutputDTO create(HechoInputDTO hechoInputDTO);
    public void deleteById(Long id);
    public PageOutputDTO getAllHechos(PageInputDTO paginacion, FiltroInputDTO filtro);
    public HechoOutputDTO updateHecho(HechoInputDTO hecho);
}