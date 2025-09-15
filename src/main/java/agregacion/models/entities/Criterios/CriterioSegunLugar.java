package agregacion.models.entities.Criterios;

import agregacion.models.entities.LocalidadA;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import agregacion.models.entities.HechoAgregacion;
import agregacion.models.entities.LugarA;
import lombok.Getter;
import lombok.Setter;

import java.util.Optional;


@Getter @Setter
@Entity @DiscriminatorValue("segun_lugar")
public class CriterioSegunLugar extends CriterioDePertenencia {
    @Column (name = "localidad")
    String localidad;
    @Column (name = "ciudad")
    String ciudad;
    @Column(name = "provincia")
    String provincia;

    @Override
    public boolean cumpleConElCriterio(HechoAgregacion hecho) {
        LocalidadA loc = hecho.getLugar().getLocalidad();
        return (this.localidad == null || loc.getNombre().equals(this.localidad))
                && (this.ciudad == null || loc.getCiudad().getNombre().equals(this.ciudad))
                && (this.provincia == null || loc.getCiudad().getProvincia().getNombre().equals(this.provincia));
    }
}

