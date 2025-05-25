package models.repositories.impl.agregacion;

import models.dtos.input.PageInputDTO;
import models.entities.Coleccion;
import org.springframework.stereotype.Repository;
import models.repositories.IColeccionRepository;

import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ColeccionRepository implements IColeccionRepository {
    private final Map<Long, Coleccion> colecciones = new HashMap<>();
    private final Map<String, Long> coleccionToId = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Coleccion save(Coleccion coleccion) {
        if(coleccion.getId() == null) {
            Long id = idGenerator.getAndIncrement();
            coleccion.setId(id);
            this.colecciones.put(id, coleccion);
            this.coleccionToId.put(coleccion.getTitulo(), id);
        } else {
            this.colecciones.put(coleccion.getId(), coleccion);
            this.coleccionToId.put(coleccion.getTitulo(), coleccion.getId());
        }
        return coleccion;
    }

    @Override
    public Boolean deleteById(Long id) {
        if(this.colecciones.get(id) == null) return false;

        this.colecciones.remove(id);
        return true;
    }

    public Coleccion getByTitulo(String titulo) {
        Long id = this.coleccionToId.get(titulo);
        return this.colecciones.get(id);
    }

    @Override
    public List<Coleccion> getAll() {
        return new ArrayList<>(this.colecciones.values());
    }

    @Override
    public List<Coleccion> getAllByPage(PageInputDTO paginacion) {
        int starIndex = (paginacion.getPage() - 1) * paginacion.getLimit();
        int endIndex = Math.min(starIndex + paginacion.getLimit(), this.colecciones.size());
        List<Coleccion> colecciones = new ArrayList<>(this.colecciones.values());

        return colecciones.subList(starIndex, endIndex);
    }

    @Override
    public Coleccion getById(Long id) {
        return this.colecciones.get(id);
    }

    @Override
    public Integer countAll() {
        return this.colecciones.size();
    }
}