package agregacion.models.entities.Criterios;

import agregacion.models.entities.HechoAgregacion;

public interface CriterioDePertenencia {

    public boolean cumpleConElCriterio(HechoAgregacion hecho);
}


