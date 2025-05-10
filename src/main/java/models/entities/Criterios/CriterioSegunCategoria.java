package models.entities.Criterios;
import models.entities.Categoria;
import models.entities.Hecho;

public class CriterioSegunCategoria implements CriterioDePertenencia {

    private Categoria categoria;
    private Long id;


    public CriterioSegunCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public boolean cumpleConElCriterio(Hecho hecho) {
        return hecho.getCategoria().getNombre().equals(this.categoria.getNombre());
    }
}
