package estadisticas.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

// PEDIDO DE TODOS LOS HECHOS
@Getter @Setter
@Entity @Table(name = "hora_hechos_segun_categoria")
public class HoraHechosSegunCategoria extends Estadisticas{
    @Column(name = "horario")
    private Integer hora;

    @Column(name = "id_categoria")
    private Long idCategoria;
    @Column(name = "categoria")
    private String categoria;

    @Column(name = "cantidad")
    private Integer cantidad;
}