package estatica.models.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "provincia")
public class ProvinciaE {
    @Id @Column(length = 10) // Uso los ids que me da la api
    private String id;

    @Column(name = "nombre")
    private String nombre;
}
