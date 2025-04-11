package entities.Criterios;

import entities.Criterios.CriterioDePertenencia;
import entities.Hecho;
import lombok.Setter;

import java.time.LocalDate;

@Setter
public class CriterioSegunFecha implements CriterioDePertenencia {

    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    @Override
    public boolean cumpleConElCriterio(Hecho hecho) {
        return hecho.getFechaAcontecimiento().isBefore(this.fechaFin) && hecho.getFechaAcontecimiento().isAfter(this.fechaInicio);
    }
}
