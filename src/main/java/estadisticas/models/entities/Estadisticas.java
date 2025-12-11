package estadisticas.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Date;

@Getter @Setter
@NoArgsConstructor
@MappedSuperclass
public abstract class Estadisticas {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha_calculo", nullable = false)
    private Date fechaCalculo = new Date(System.currentTimeMillis());
}
