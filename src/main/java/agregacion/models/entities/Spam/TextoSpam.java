package agregacion.models.entities.Spam;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@Entity @Table(name = "spam")
public class TextoSpam {

    public TextoSpam(String texto, Boolean esSpam) {
        this.esSpam = esSpam;
        this.texto = texto;

    }
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "texto", columnDefinition = "TEXT")
    private String texto;

    @Column(name = "tipo_spam")
    private Boolean esSpam;
}
