package models.repositories.general;

import models.entities.Commons.Categoria;

import java.util.List;

public interface ICategoriaRepository {
    public Categoria save(Categoria categoria);
    public Boolean deleteByCategoria(Categoria categoria);
    public List<Categoria> getAll();
    public Categoria getByName(String nombre);
    public Categoria getById(Long id);
}

