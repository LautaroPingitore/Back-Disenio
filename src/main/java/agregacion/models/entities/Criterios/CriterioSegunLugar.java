package agregacion.models.entities.Criterios;

import lombok.Data;
import agregacion.models.entities.HechoAgregacion;
import Z_deprecados.entities.Pais;

@Data
public class CriterioSegunLugar implements CriterioDePertenencia {
    private Pais pais;

    public CriterioSegunLugar(Pais pais) {
        this.pais = pais;
    }
    @Override
    public boolean cumpleConElCriterio(HechoAgregacion hecho) {
        return hecho.getCiudad()
                .getPaisOrigen()
                .equals(pais);
    }
}
