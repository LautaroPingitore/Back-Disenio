package models.entities.Agregacion.Criterios;
import lombok.Data;
import models.entities.Agregacion.HechoAgregacion;
import models.entities.Commons.Categoria;

@Data
public class CriterioSegunCategoria implements CriterioDePertenencia {

    private Categoria categoria;

    public CriterioSegunCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public boolean cumpleConElCriterio(HechoAgregacion hecho) {
        return hecho.getCategoria().getNombre().equals(this.categoria.getNombre());
    }
}
