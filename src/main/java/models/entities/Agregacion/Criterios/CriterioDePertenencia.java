package models.entities.Agregacion.Criterios;

import models.entities.Agregacion.HechoAgregacion;

public interface CriterioDePertenencia {

    public boolean cumpleConElCriterio(HechoAgregacion hecho);
}


