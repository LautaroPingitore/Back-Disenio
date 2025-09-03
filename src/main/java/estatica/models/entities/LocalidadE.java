package estatica.models.entities;

import dinamica.models.entities.CiudadD;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "localidad")
public class LocalidadE {
    @Id @Column(length = 10)  // Uso los ids que me da la api
    private String id;

    @Column(name = "nombre")
    private String nombre;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "ciudad_id")
    private CiudadE ciudad;
}
