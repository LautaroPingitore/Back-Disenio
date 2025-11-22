package estatica.models.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Date;


@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class HechoEstatica {
    private Long id;

    private String titulo;

    private String descripcion;

    private CategoriaE categoria;

    private LugarE lugar;

    private Date fechaAcontecimiento;

    private Date fechaCarga;

    public HechoEstatica(String titulo, String descripcion, CategoriaE categoria, LugarE lugar, Date fechaAcontecimiento) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.lugar = lugar;
        this.fechaAcontecimiento = fechaAcontecimiento;
        this.fechaCarga = new Date(System.currentTimeMillis());
    }
}
