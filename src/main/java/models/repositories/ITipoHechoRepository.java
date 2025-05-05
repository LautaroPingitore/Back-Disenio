package models.repositories;

import models.entities.TipoHecho;

import java.util.List;

public interface ITipoHechoRepository {
    public void guardarTipoHecho(TipoHecho tipoHecho);
    public void eliminarTipoHecho(TipoHecho tipoHecho);
    public List<TipoHecho> obtenerTipoHechos();
    public TipoHecho obtenerTipoHechoPorNombre(TipoHecho tipoHecho);
    public TipoHecho obtenerTipoHechoPorId(Long id);
}
