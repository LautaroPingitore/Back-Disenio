package agregacion.models.entities.Criterios;

import lombok.Data;
import agregacion.models.entities.HechoAgregacion;
import agregacion.models.entities.LugarA;

@Data
public class CriterioSegunLugar implements CriterioDePertenencia {
    private LugarA lugar;

    public CriterioSegunLugar(LugarA lugar) {
        this.lugar = lugar;
    }

    //TODO : Ver si comparar por localidad.
    @Override
    public boolean cumpleConElCriterio(HechoAgregacion hecho) {
        return hecho.getLugar().getLocalidad()
                .equals(lugar.getLocalidad());
    }
}

