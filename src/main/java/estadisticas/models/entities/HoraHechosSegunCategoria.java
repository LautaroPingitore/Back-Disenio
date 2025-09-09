package estadisticas.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

// PEDIDO DE TODOS LOS HECHOS
@Getter @Setter
@Entity @Table(name = "hora_hechos_segun_categoria")
public class HoraHechosSegunCategoria extends Estadisticas{
    @Column(name = "horario")
    private LocalTime horario;

    @Column(name = "id_categoria")
    private Long idCategoria;

    @Column(name = "cantidad")
    private Integer cantidad;
}