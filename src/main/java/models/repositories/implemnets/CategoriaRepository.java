package models.repositories.implemnets;

import models.entities.Categoria;
import org.springframework.stereotype.Repository;
import models.repositories.ICategoriaRepository;

import java.util.ArrayList;
import java.util.List;


@Repository
public class CategoriaRepository implements ICategoriaRepository {
    private List<Categoria> categorias;
    private Long nexId;

    public CategoriaRepository() {
        this.categorias = new ArrayList<>();
        this.nexId = 0L;
    }

    @Override
    public void guardarCategoria(Categoria categoria) {
        categoria.setId(this.nexId);
        this.categorias.add(categoria);
        this.nexId++;
    }

    @Override
    public void eliminarCategoria(Categoria categoria) {
            this.categorias.remove(categoria);
    }

    @Override
    public List<Categoria> obtenerCategorias() {
        return  this.categorias;
    }

    @Override
    public Categoria obtenerCategoriaPorNombre(String nombre) {
        return this.categorias
                .stream()
                .filter(c -> c.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElse(null);
    }


    @Override
    public Categoria obtenerCategoriaPorId(Long id) {
        return this.categorias.stream().filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
