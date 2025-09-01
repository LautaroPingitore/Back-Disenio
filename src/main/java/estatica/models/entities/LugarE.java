package estatica.models.entities;

import dinamica.models.entities.HechoDinamica;
import dinamica.models.entities.LocalidadD;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "lugar_hecho")
public class LugarE {
    @Id @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;
    @Column(name = "latitud")
    private Long latitud;
    @Column(name = "longitud")
    private Long longitud;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "localidad_id")
    private LocalidadD localidad;
    @OneToMany(mappedBy = "lugar", fetch = FetchType.LAZY)
    private List<HechoDinamica> hechos;
}

