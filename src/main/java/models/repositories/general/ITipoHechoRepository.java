package models.repositories.general;

import models.entities.Commons.TipoHecho;

import java.util.List;

public interface ITipoHechoRepository {
    public TipoHecho save(TipoHecho tipoHecho);
    public Boolean deleteByTipo(TipoHecho tipoHecho);
    public List<TipoHecho> getAll();
    public TipoHecho getByTipo(String tipoHecho);
    public TipoHecho getById(Long id);
}
