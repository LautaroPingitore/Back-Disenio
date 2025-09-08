package agregacion.models.entities.Consenso;

import agregacion.models.entities.HechoAgregacion;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.util.List;

@Entity
@DiscriminatorValue("multiples_menciones")
public class MultiplesMenciones extends ConsensoBasico {
    @Override
    protected Boolean metodoVerificacion(List<HechoAgregacion> lista) {
        return lista.size() >= 2;
    }

    @Override
    public String getString() {
        return "Curacion Multiples Menciones";
    }
}