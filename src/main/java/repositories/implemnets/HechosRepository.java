package repositories.implemnets;

import entities.Hecho;
import entities.TituloHecho;
import repositories.IHechosRepository;

import java.util.ArrayList;
import java.util.List;

public class HechosRepository implements IHechosRepository {
    private List<Hecho> hechos;

    public HechosRepository() {
        this.hechos = new ArrayList<>();
    }

    @Override
    public void guardarHecho(Hecho hecho) {
        this.hechos.add(hecho);
       // hecho.setId(this.hechos.size());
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



}
