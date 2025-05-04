package repositories;

import entities.Hecho;
import entities.TituloHecho;

import java.util.List;

public interface ISolicitudEliminacioRepository {
    public void guardarHecho(Hecho hecho);
    public void eliminarHecho(Hecho hecho);
    public List<Hecho> obtenerHechos();
    public Hecho obtenerHechoPorNombre(TituloHecho titulo);
    public Hecho obtenerHechoPorId(int id);
}
