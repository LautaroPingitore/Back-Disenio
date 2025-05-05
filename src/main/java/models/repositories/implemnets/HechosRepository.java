package models.repositories.implemnets;

import models.entities.Hecho;
import models.entities.TituloHecho;
import org.springframework.stereotype.Repository;
import models.repositories.IHechosRepository;

import java.util.ArrayList;
import java.util.List;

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
    public void eliminarHecho(Hecho hecho) {
        this.hechos.remove(hecho);
    }

    @Override
    public List<Hecho> obtenerHechos() {
        return this.hechos;
    }

    @Override
    public Hecho obtenerHechoPorNombre(TituloHecho titulo) {
        return this.hechos.stream()
                .filter(hecho -> hecho.getTitulo().getNombre().equalsIgnoreCase(titulo.getNombre()))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Hecho obtenerHechoPorId(int id) {
        return this.hechos.stream()
                .filter(hecho -> hecho.getId() == id)
                .findFirst()
                .orElse(null);
    }





}
