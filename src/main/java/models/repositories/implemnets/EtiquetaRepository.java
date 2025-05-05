package models.repositories.implemnets;

import models.entities.Etiqueta;
import org.springframework.stereotype.Repository;
import models.repositories.IEtiquetaRepository;

import java.util.List;
import java.util.ArrayList;

@Repository
public class EtiquetaRepository implements IEtiquetaRepository {
    private List<Etiqueta> etiquetas;
    private Long nextId;

    public EtiquetaRepository() {
        this.etiquetas = new ArrayList<>();
        this.nextId = 0L;
    }

    @Override
    public void guardarEtiqueta(Etiqueta etiqueta) {
        etiqueta.setId(this.nextId);
        this.etiquetas.add(etiqueta);
        this.nextId++;
    }

    @Override
    public void eliminarEtiqueta(Etiqueta etiqueta) {
        this.etiquetas.remove(etiqueta);
    }

    @Override
    public Etiqueta obtenerEtiquetaPorNombre(Etiqueta etiqueta) {
        return this.etiquetas.stream()
                .filter(e -> e.getNombre().equalsIgnoreCase(etiqueta.getNombre()))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Etiqueta> obtenerEtiquetas() {
        return this.etiquetas;
    }

    @Override
    public Etiqueta obtenerEtiquetaPorId(Long id) {
        return this.etiquetas.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
