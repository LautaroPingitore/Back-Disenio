package agregacion.models.entities.Criterios;

import agregacion.models.entities.Coleccion;
import agregacion.models.entities.HechoAgregacion;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@Entity @Table(name = "criterio_de_pertenencia")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_criterio", discriminatorType = DiscriminatorType.STRING)
public abstract class CriterioDePertenencia {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch =  FetchType.LAZY) @JoinTable(name = "coleccion_id")
    private Coleccion coleccion;

    public boolean cumpleConElCriterio(HechoAgregacion hecho) {
        return true;
    }
}


