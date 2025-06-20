package models.entities.Agregacion.Criterios;

import lombok.Data;
import models.entities.Agregacion.HechoAgregacion;
import java.util.Date;

@Data
public class CriterioSegunFecha implements CriterioDePertenencia {

    private Date fechaInicio;
    private Date fechaFin;


    public CriterioSegunFecha(Date fechaInicio, Date fechaFin) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    @Override
    public boolean cumpleConElCriterio(HechoAgregacion hecho) {
        return hecho.getFechaAcontecimiento().before(this.fechaFin) && hecho.getFechaAcontecimiento().after(this.fechaInicio);
    }
}
