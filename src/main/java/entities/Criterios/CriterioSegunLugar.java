package entities.Criterios;

import entities.Criterios.CriterioDePertenencia;
import entities.Hecho;
import entities.Lugar;

public class CriterioSegunLugar implements CriterioDePertenencia {
    private Lugar lugar;
    @Override
    public boolean cumpleConElCriterio(Hecho hecho) {
        return hecho.getLugar().getPais().equals(lugar.getPais());
    }
}
