package models.entities.Dinamica;

import jakarta.persistence.*;
import lombok.*;
import models.entities.Commons.*;
import models.entities.Dinamica.clasesComunes.CategoriaD;
import models.entities.Dinamica.clasesComunes.CiudadD;
import models.entities.Dinamica.clasesComunes.EtiquetaD;
import models.entities.Dinamica.clasesComunes.MultimediaD;

import java.util.Date;
import java.util.List;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Entity @Table(name = "solicitud_cambio")
public class SolicitudCambio {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "hecho_id", nullable = false)
    private HechoDinamica hecho;

    @Column(name = "nuevo_titulo")
    private String titulo;

    @Column(name = "nueva_descripcion")
    private String descripcion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "nueva_categoria")
    private CategoriaD categoria;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "nueva_ciudad")
    private CiudadD ciudad;

    @Column(name = "nueva_fecha_hecho")
    private Date fechaAcontecimiento;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "etiqueta_solicitud",
            joinColumns = @JoinColumn(name = "solicitud_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "etiqueta_id", referencedColumnName = "id")
    )
    private List<EtiquetaD> etiquetas;

    @ElementCollection
    @CollectionTable(name = "multimedia_solicitud", joinColumns = @JoinColumn(name = "solicitud_id"))
    private List<MultimediaD> multimedia;

    @Column(name = "resuelta")
    private Boolean resuelta;
}
