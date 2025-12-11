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

    @Column(nullable = false, name = "hijo_limpio")
    private String hijoLimpio;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "raiz_id", nullable = false)
    private StringRaiz padre;

    public void setHijo(String hijo, INormalizador normalizador) {
        this.hijo = hijo;
        if (normalizador != null) {
            this.hijoLimpio = normalizador.limpiar(hijo);
        }
    }
}
