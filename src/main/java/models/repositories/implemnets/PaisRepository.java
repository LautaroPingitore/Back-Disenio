package models.repositories.implemnets;

import models.entities.Pais;
import org.springframework.stereotype.Repository;
import models.repositories.IPaisRepository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PaisRepository implements IPaisRepository {
    private List<Pais> paises;
    private Long nextId;

    public PaisRepository() {
        this.paises = new ArrayList<>();
        this.nextId = 0L;
    }

    @Override
    public void guardarPais(Pais pais) {
        pais.setId(this.nextId);
        this.paises.add(pais);
        this.nextId++;
    }

    @Override
    public void eliminarPais(Pais pais) {
        this.paises.remove(pais);
    }

    @Override
    public List<Pais> obtenerPaises() {
        return this.paises;
    }

    @Override
    public Pais obtenerPaisPorNombre(String nombre) {
        return this.paises.stream()
                .filter(p -> p.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Pais obtenerPaisPorId(Long id) {
        return this.paises.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
