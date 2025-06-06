package models.entities.Agregacion.Criterios;
import models.entities.Commons.Categoria;
import models.entities.Hecho;

public class CriterioSegunCategoria implements CriterioDePertenencia {

    private Categoria categoria;

    public CriterioSegunCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public boolean cumpleConElCriterio(Hecho hecho) {
        return hecho.getCategoria().getNombre().equals(this.categoria.getNombre());
    }
}
