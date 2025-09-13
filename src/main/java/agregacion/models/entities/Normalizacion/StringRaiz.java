package agregacion.models.entities.Normalizacion;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Fetch;

import java.util.List;

@Getter @Setter
@NoArgsConstructor
@Entity @Table(name = "normalizador_raiz")
public class StringRaiz {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "raiz", unique = true, nullable = false, columnDefinition = "VARCHAR(64)")
    private String raiz;

    @OneToMany(mappedBy = "padre", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    List<StringHijo> hijos;

    public StringHijo getHijoById(Long id) {
        for(StringHijo hijo : this.hijos) {
            if(hijo.getId().equals(id)) {
                return hijo;
            }
        }
        return null;
    }
}