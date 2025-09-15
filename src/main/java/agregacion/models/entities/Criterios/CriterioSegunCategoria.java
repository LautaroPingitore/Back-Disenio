package agregacion.models.entities.Criterios;

import agregacion.models.entities.HechoAgregacion;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Entity @DiscriminatorValue("segun_categoria")
public class CriterioSegunCategoria extends CriterioDePertenencia {
    @Column(name = "nombre_categoria")
    private String categoria;

    @Override
    public boolean cumpleConElCriterio(HechoAgregacion hecho) {
        return hecho.getCategoria().getNombre().trim().equalsIgnoreCase(this.categoria.trim());
    }
}
