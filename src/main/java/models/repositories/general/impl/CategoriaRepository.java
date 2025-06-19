package models.repositories.general.impl;
import models.entities.Commons.Categoria;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import models.repositories.general.ICategoriaRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Profile("General")
@Repository
public class CategoriaRepository implements ICategoriaRepository {
    private final Map<Long, Categoria> categorias = new HashMap<>();
    private final Map<String, Long> categoriaToId = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Categoria save(Categoria categoria) {
        if(categoria.getId() == null) {
            Long id = idGenerator.getAndIncrement();
            categoria.setId(id);
            this.categorias.put(id, categoria);
            this.categoriaToId.put(categoria.getNombre(), id);
        } else {
            this.categorias.put(categoria.getId(), categoria);
            this.categoriaToId.put(categoria.getNombre(), categoria.getId());
        }
        return categoria;
    }

    @Override
    public Boolean deleteByCategoria(Categoria categoria) {
        if(categoria.getId() == null) return false;
        if(this.categorias.get(categoria.getId()) == null) return false;

        this.categorias.remove(categoria.getId());
        this.categoriaToId.remove(categoria.getNombre());
        return true;
    }

    @Override
    public List<Categoria> getAll() {
        return  new ArrayList<>(this.categorias.values());
    }

    @Override
    public Categoria getByName(String nombre) {
        Long id = this.categoriaToId.get(nombre);
        return this.categorias.get(id);
    }

    @Override
    public Categoria getById(Long id) {
        return this.categorias.get(id);
    }
}
