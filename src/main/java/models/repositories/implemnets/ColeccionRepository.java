package models.repositories.implemnets;

import models.entities.Coleccion;
import org.springframework.stereotype.Repository;
import models.repositories.IColeccionRepository;
import java.util.List;
import java.util.ArrayList;

@Repository
public class ColeccionRepository implements IColeccionRepository {
    private List <Coleccion> colecciones;
    private Long nextId;

    public ColeccionRepository() {
        this.colecciones = new ArrayList<>();
        this.nextId = 0L;
    }

    @Override
    public void guardarColeccion(Coleccion coleccion) {
        coleccion.setId(nextId);
        this.colecciones.add(coleccion);
        this.nextId++;
    }

    @Override
    public void eliminarColeccion(Coleccion coleccion) {
        this.colecciones.remove(coleccion);
    }

    public Coleccion obtenerColeccionPorTitulo(String titulo) {
        return this.colecciones.stream()
                .filter(c -> c.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Coleccion> obtenerColecciones() {
        return this.colecciones;
    }

    @Override
    public Coleccion obtenerColeccionPorId(Long id) {
        return this.colecciones.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Integer countAll() {
        return this.colecciones.size();
    }
}
