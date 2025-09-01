package estatica.models.entities;

import jakarta.persistence.*;
import lombok.*;

import jakarta.persistence.Entity;
import agregacion.models.entities.CargaOrigen;
import Z_deprecados.entities.Categoria;

import java.util.Date;


@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "hecho")
public class HechoEstatica {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo", unique = true, nullable = false, columnDefinition = "VARCHAR(64)")
    private String titulo;

    @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "categoria_id", nullable = false)
    private CategoriaE categoria;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "lugar_id", nullable = false)
    private LugarE lugar;

    @Column(name = "fecha_hecho", nullable = false)
    private Date fechaAcontecimiento;

    @Column(name = "fecha_creacion", updatable = false, nullable = false)
    private Date fechaCarga;

    public HechoEstatica(String titulo, String descripcion, CategoriaE categoria, LugarE lugar, Date fechaAcontecimiento) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.lugar = lugar;
        this.fechaAcontecimiento = fechaAcontecimiento;
        this.fechaCarga = new Date();
    }
}
