package agregacion.models.entities.Criterios;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import agregacion.models.entities.HechoAgregacion;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter @Setter
@Entity @DiscriminatorValue("segun_fecha")
public class CriterioSegunFecha extends CriterioDePertenencia {
    @Column(name = "fecha_inicio")
    private Date fechaInicio;

    @Column(name = "fecha_fin")
    private Date fechaFin;

    @Override
    public boolean cumpleConElCriterio(HechoAgregacion hecho) {
        return hecho.getFechaAcontecimiento().before(this.fechaFin) && hecho.getFechaAcontecimiento().after(this.fechaInicio);
    }
}
