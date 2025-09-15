package agregacion.models.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "lugar_hecho")
public class LugarA {
    @Id @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Column(name = "latitud")
    private Long latitud;

    @Column(name = "longitud")
    private Long longitud;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "localidad_id")
    private LocalidadA localidad;

    @OneToMany(mappedBy = "lugar", fetch = FetchType.LAZY)
    private List<HechoAgregacion> hechos;
}
