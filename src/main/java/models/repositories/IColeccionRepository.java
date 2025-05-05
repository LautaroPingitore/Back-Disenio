package models.repositories;

import models.entities.Coleccion;

import java.util.List;

public interface IColeccionRepository {
    public void guardarColeccion(Coleccion coleccion);
    public void eliminarColeccion(Coleccion coleccion);
    public Coleccion obtenerColeccionPorNombre(Coleccion coleccion);
    public List<Coleccion> obtenerColecciones();
    public Coleccion obtenerColeccionPorId(Long id);
}
