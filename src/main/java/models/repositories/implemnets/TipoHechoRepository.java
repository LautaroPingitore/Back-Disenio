package models.repositories.implemnets;

import models.entities.TipoHecho;
import org.springframework.stereotype.Repository;
import models.repositories.ITipoHechoRepository;

import java.util.List;
import java.util.ArrayList;

@Repository
public class TipoHechoRepository implements ITipoHechoRepository {
    private List<TipoHecho> tiposHechos;

    public TipoHechoRepository() {
        this.tiposHechos = new ArrayList<>();
    }

    @Override
    public void guardarTipoHecho(TipoHecho tipoHecho) {
        this.tiposHechos.add(tipoHecho);
    }

    @Override
    public void eliminarTipoHecho(TipoHecho tipoHecho) {
        this.tiposHechos.remove(tipoHecho);
    }

    @Override
    public List<TipoHecho> obtenerTipoHechos() {
        return this.tiposHechos;
    }

    @Override
    public TipoHecho obtenerTipoHechoPorNombre(TipoHecho tipoHecho) {
        return this.tiposHechos.stream().filter(t -> t.getTipoHecho().equalsIgnoreCase(tipoHecho.getTipoHecho()))
                .findFirst()
                .orElse(null);
    }

    @Override
    public TipoHecho obtenerTipoHechoPorId(Long id) {
        return this.tiposHechos.stream().filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
