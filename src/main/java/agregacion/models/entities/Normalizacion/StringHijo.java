package agregacion.models.entities.Normalizacion;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@Entity @Table(name = "normalizador_hijo")
public class StringHijo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "hijo", unique = true, nullable = false, columnDefinition = "VARCHAR(64)")
    private String hijo;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "raiz_id", nullable = false)
    private StringRaiz padre;
}
