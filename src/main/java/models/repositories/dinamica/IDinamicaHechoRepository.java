package models.repositories.dinamica;

import models.dtos.input.PageInputDTO;
import models.entities.Agregacion.FiltroHecho;
import models.entities.Dinamica.HechoDinamica;

import java.util.List;

public interface IDinamicaHechoRepository {
    public HechoDinamica save(HechoDinamica hechoDinamica);
    public HechoDinamica getById(Long idHecho);
    public HechoDinamica getByTitulo(String titulo);
    public List<HechoDinamica> getAll();
    public List<HechoDinamica> getAllByPage(PageInputDTO page);
    public List<HechoDinamica> getHechosEditables();

    public Integer countAll();
}
