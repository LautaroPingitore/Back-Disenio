package models.repositories.agregacion.impl;

import models.dtos.input.PageInputDTO;
import models.entities.Agregacion.Coleccion;
import models.repositories.agregacion.IColeccionRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;

@Profile("Agregacion")
@Repository
public class ColeccionRepository implements IColeccionRepository {
    private final Map<String, Coleccion> colecciones = new HashMap<>();
    private final Map<String, String> coleccionToId = new HashMap<>();

    @Override
    public Coleccion save(Coleccion coleccion) {
        if(coleccion.getId() == null) {
            String id = UUID.randomUUID().toString();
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
    public Boolean deleteById(String id) {
        if(this.colecciones.get(id) == null) return false;

        this.colecciones.get(id).setEliminado(true);
        return true;
    }

    public Coleccion getByTitulo(String titulo) {
        String id = this.coleccionToId.get(titulo);
        return this.getById(id);
    }

    @Override
    public List<Coleccion> getAll() {
        return new ArrayList<>(this.colecciones.values());
    }

    @Override
    public List<Coleccion> getAllByPage(PageInputDTO paginacion) {
        int starIndex = (paginacion.getPage() - 1) * paginacion.getLimit();
        int endIndex = Math.min(starIndex + paginacion.getLimit(), this.colecciones.size());
        List<Coleccion> colecciones = this.colecciones.values().stream().toList().stream().filter(c -> !c.getEliminado()).toList();

        return colecciones.subList(starIndex, endIndex);
    }

    @Override
    public Coleccion getById(String id) {
        var coleccion = this.colecciones.get(id);
        if(coleccion == null || coleccion.getEliminado()) return null;

        return coleccion;
    }

    @Override
    public Integer countAll() {
        return this.colecciones.size();
    }
}