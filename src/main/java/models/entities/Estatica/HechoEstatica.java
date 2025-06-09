package models.entities.Estatica;

import lombok.Data;
import models.entities.Commons.CargaOrigen;
import models.entities.Commons.Categoria;
import models.entities.Commons.Coordenadas;
import models.entities.Commons.TipoHecho;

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
    private TipoHecho tipoHecho;
}
