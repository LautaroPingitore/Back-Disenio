package estadisticas.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

// PEDIDO DE TODOS LOS HECHOS
@Getter @Setter
@Entity @Table(name = "provincia_con_mas_hechos")
public class CategoriaConMasHechos extends Estadisticas {
    @Column(name = "id_categoria", nullable = false)
    private Long idCategoria;

    @Column(name = "categoria", nullable = false)
    private String categoria;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;
}
