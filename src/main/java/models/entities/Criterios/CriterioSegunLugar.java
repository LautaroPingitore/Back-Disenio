package models.entities.Criterios;

import models.entities.Hecho;
import models.entities.Pais;

public class CriterioSegunLugar implements CriterioDePertenencia {
    private Pais pais;

    public CriterioSegunLugar(Pais pais) {
        this.pais = pais;
    }
    @Override
    public boolean cumpleConElCriterio(Hecho hecho) {
        return hecho.getLugar().getPais().equals(pais);
    }
}
