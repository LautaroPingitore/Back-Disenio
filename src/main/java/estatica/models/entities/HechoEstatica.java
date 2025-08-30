package estatica.models.entities;

import lombok.Data;
import agregacion.models.entities.CargaOrigen;
import Z_deprecados.entities.Categoria;
import Z_deprecados.entities.Coordenadas;

import java.util.Date;

@Data
public class HechoEstatica {
    private Long id;
    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Coordenadas coordenadas;
    private Date fechaAcontecimiento;
    private Date fechaCarga;
    private CargaOrigen cargaOrigen;

    public HechoEstatica(String titulo, String descripcion, Categoria categoria, Coordenadas coordenadas, Date fechaAcontecimiento, Date fechaCarga, CargaOrigen cargaOrigen) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.coordenadas = coordenadas;
        this.fechaAcontecimiento = fechaAcontecimiento;
        this.fechaCarga = fechaCarga;
        this.cargaOrigen = cargaOrigen;
    }
}
