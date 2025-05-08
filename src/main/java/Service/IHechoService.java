package Service;

import models.dtos.input.HechoInputDTO;
import models.dtos.output.HechoOutputDTO;
import models.entities.Hecho;

import java.util.List;

public interface IHechoService {
    public HechoOutputDTO crear(HechoInputDTO hechoInputDTO);
    public void eliminarHecho(Long id);
    public List<HechoOutputDTO> getAllHechos();
    public void updateHecho(Hecho hecho);
}