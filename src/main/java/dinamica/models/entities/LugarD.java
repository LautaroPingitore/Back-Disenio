package dinamica.models.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "lugar_hecho")
public class LugarD {
    @Id @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Column(name = "latitud")
    private Long latitud;

    @Column(name = "longitud")
    private Long longitud;

    @Column(name = "localidad")
    private String localidad;

    @Column(name = "ciudad")
    private String ciudad;

    @Column(name = "provincia")
    private String provincia;

    @OneToMany(mappedBy = "lugar", fetch = FetchType.LAZY)
    private List<HechoDinamica> hechos;
}
