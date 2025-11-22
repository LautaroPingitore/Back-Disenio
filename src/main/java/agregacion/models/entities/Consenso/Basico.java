package agregacion.models.entities.Consenso;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("basico")
public class Basico extends ConsensoBasico {
    @Override
    public String getString() {
        return "basico";
    }
}
