package dinamica.models.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "provincia")
public class ProvinciaD {
    @Id @Column(length = 10) // La api devuelve un id tipo string
    private String id;

    @Column(name = "nombre")
    private String nombre;
}
