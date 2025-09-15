package estadisticas.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;import lombok.Getter;
import lombok.Setter;

// PEDIDO DE TODOS LOS HECHOS
@Getter @Setter
@Entity @Table(name = "provincia_con_mas_hechos_en_coleccion")
public class ProvinciaConMasHechosEnColeccion extends Estadisticas {
    @Column(name = "id_coleccion", nullable = false)
    private String idColeccion;

    @Column(name = "id_provincia", nullable = false)
    private String provinciaId;
    @Column(name = "provincia", nullable = false)
    private String provincia;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;
}
