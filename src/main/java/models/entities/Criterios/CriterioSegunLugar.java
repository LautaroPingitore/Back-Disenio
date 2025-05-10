package models.entities.Criterios;

import models.entities.Hecho;
import models.entities.Lugar;

public class CriterioSegunLugar implements CriterioDePertenencia {
    private Lugar lugar;
    private Long id;


    public CriterioSegunLugar(Lugar lugar) {
        this.lugar = lugar;
    }
    @Override
    public boolean cumpleConElCriterio(Hecho hecho) {
        return hecho.getLugar().getPais().equals(lugar.getPais());
    }
}
