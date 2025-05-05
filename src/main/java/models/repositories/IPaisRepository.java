package models.repositories;

import models.entities.Pais;

import java.util.List;

public interface IPaisRepository {
    public void guardarPais(Pais pais);
    public void eliminarPais(Pais pais);
    public List<Pais> obtenerPaises();
    public Pais obtenerPaisPorNombre(String nombrePais);
    public Pais obtenerPaisPorId(Long id);
}
