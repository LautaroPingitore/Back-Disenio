package models.entities.Agregacion.Criterios;

import models.entities.Hecho;

public interface CriterioDePertenencia {

    public boolean cumpleConElCriterio(Hecho hecho);
}


