package dinamica.models.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Entity @Table(name = "ciudad")
public class CiudadD {
    @Id @Column(length = 10) // La api devuelve un id tipo string
    private String id;

    @Column(name = "nombre")
    private String nombre;

    @ManyToOne(fetch =  FetchType.LAZY) @JoinColumn(name = "provincia_id")
    private ProvinciaD provincia;
}
