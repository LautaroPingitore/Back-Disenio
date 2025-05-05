package models.repositories;

import models.entities.Hecho;
import models.entities.TituloHecho;

import java.util.List;

public interface IHechosRepository {
    public void guardarHecho(Hecho hecho);
    public void eliminarHecho(Hecho hecho);
    public List<Hecho> obtenerHechos();
    public Hecho obtenerHechoPorNombre(TituloHecho titulo);
    public Hecho obtenerHechoPorId(Long id);
}
