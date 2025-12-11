package estadisticas.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

// PEDIDO DE TODOS LOS HECHOS
@Getter @Setter
@Entity @Table(name = "provincia_con_mas_hechos_con_categoria")
public class ProvinciaConMasHechosConCategoria extends Estadisticas {
    @Column(name = "provincia", nullable = false)
    private String provincia;

    @Column(name = "categoria", nullable = false)
    private String categoria;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;
}
