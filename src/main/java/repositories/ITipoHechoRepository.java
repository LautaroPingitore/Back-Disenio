package repositories;

import entities.Hecho;
import entities.TipoHecho;
import entities.TituloHecho;

import java.util.List;

public interface ITipoHechoRepository {
    public void guardarTipoHecho(TipoHecho tipoHecho);
    public void eliminarTipoHecho(TipoHecho tipoHecho);
    public List<TipoHecho> obtenerTipoHechos();
    public TipoHecho obtenerTipoHechoPorNombre(TipoHecho tipoHecho);
    public TipoHecho obtenerTipoHechoPorId(Long id);
}
