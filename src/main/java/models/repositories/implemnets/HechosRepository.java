package models.repositories.implemnets;

import models.entities.FiltroHecho;
import models.entities.Hecho;
import org.springframework.stereotype.Repository;
import models.repositories.IHechosRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

@Repository
public class HechosRepository implements IHechosRepository {
    private List<Hecho> hechos;
    private Long nextId;

    public HechosRepository() {
        this.hechos = new ArrayList<>();
        this.nextId = 0L;
    }

    @Override
    public void guardarHecho(Hecho hecho) {
        this.hechos.add(hecho);
        hecho.setId(this.nextId);
        this.nextId++;
    }

    @Override
    public Boolean eliminarHechoPorId(Long id) {
        Hecho hechoEliminado = this.obtenerHechoPorId(id);
        if(hechoEliminado == null) return false;

        int index = this.hechos.indexOf(hechoEliminado);

        hechoEliminado.eliminarHecho();
        this.updateHecho(index, hechoEliminado);
        return true;
    }

    @Override
    public List<Hecho> obtenerHechos(FiltroHecho filtro) {
        return this.hechos.stream().filter(filtro::cumpleConFiltros).toList();
    }

    @Override
    public Hecho obtenerHechoPorNombre(String titulo) {
        return this.hechos.stream()
                .filter(hecho -> hecho.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Hecho obtenerHechoPorId(Long id) {
        return this.hechos.stream()
                .filter(hecho -> hecho.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Hecho updateHecho(int index, Hecho hechoNuevo) {
        this.hechos.set(index, hechoNuevo);
        return hechoNuevo;
    }
}