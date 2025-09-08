package agregacion.models.entities.Consenso;

import agregacion.models.entities.HechoAgregacion;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.util.List;

@Entity
@DiscriminatorValue("mayoria_simple")
public class MayoriaSimple extends ConsensoBasico {
    @Override
    protected Boolean metodoVerificacion(List<HechoAgregacion> lista) {
        return lista.size() >= (int) Math.floor(this.cantFuentes / 2.0);
    }

    @Override
    public String getString() {
        return "Curacion Mayoria Simple";
    }
}
