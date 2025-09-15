package dinamica.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@Entity @Table(name = "localidad")
public class LocalidadD {
    @Id @Column(length = 10) // La api devuelve un id tipo string
    private String id;

    @Column(name = "nombre")
    private String nombre;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "ciudad_id")
    private CiudadD ciudad;
}
