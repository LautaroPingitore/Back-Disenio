package agregacion.models.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@NoArgsConstructor
@Entity @Table(name = "solicitud_eliminacion")
public class SolicitudEliminacion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "hecho_id", nullable = false)
    private HechoAgregacion hecho;

    @Column(name = "justificacion", nullable = false, columnDefinition = "VARCHAR(500)")
    private String justificacion;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoSolicitud estado;

    @Column(name = "fecha_creacion", updatable = false, nullable = false)
    private Date fechaCreacion;

    @Column(name = "fecha_resolucion", nullable = true)
    private Date fechaResolucion;

    private SolicitudEliminacion(Builder builder) {
        this.hecho = builder.hecho;
        this.justificacion = builder.justificacion;
        this.estado = EstadoSolicitud.PENDIENTE;
        this.fechaCreacion = new Date(System.currentTimeMillis());
    }

    public void manejarSolicitud(Boolean seElimina) {
        if (seElimina) {
            this.setEstado(EstadoSolicitud.APROBADA);
            hecho.eliminarHecho();
        } else {
            this.setEstado(EstadoSolicitud.RECHAZADA);
        }
    }

    public static class Builder {

        private final String justificacion;
        private final HechoAgregacion hecho;

        public Builder(String justificacion, HechoAgregacion hecho) {
            this.justificacion = justificacion;
            this.hecho = hecho;
        }

        public SolicitudEliminacion build() {
            return new SolicitudEliminacion(this);
        }


    }

    @Override
    public String toString() {
        return "Hecho: " + this.hecho.getTitulo() + " \n Justificacion: " + justificacion + "\n";
    }
}
