package models.entities.Agregacion.Criterios;

import models.entities.Agregacion.HechoAgregacion;
import models.entities.Hecho;
import models.entities.Commons.Pais;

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
