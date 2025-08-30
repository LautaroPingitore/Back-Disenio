package agregacion.models.entities.Criterios;
import lombok.Data;
import agregacion.models.entities.HechoAgregacion;
import Z_deprecados.entities.Categoria;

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
