package agregacion.models.entities.Consenso;

import agregacion.models.entities.HechoAgregacion;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.util.List;

@Entity @DiscriminatorValue("absoluta")
public class Absoluta extends ConsensoBasico {
    @Override
    protected Boolean metodoVerificacion(List<HechoAgregacion> lista) {
        return lista.size() >= this.cantFuentes;
    }

    @Override
    public String getString() {return "Curacion Absoluta";}
}