package models.repositories;

import models.entities.Categoria;

import java.util.List;

public interface ICategoriaRepository {
    public void guardarCategoria(Categoria categoria);
    public void eliminarCategoria(Categoria categoria);
    public List<Categoria> obtenerCategorias();
    public Categoria obtenerCategoriaPorNombre(String nombre);
    public Categoria obtenerCategoriaPorId(Long id);
}
