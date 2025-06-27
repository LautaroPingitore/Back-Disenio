package models.entities.Proxy;

import lombok.Data;
import models.entities.Commons.CargaOrigen;
import models.entities.Commons.Categoria;
import models.entities.Commons.Coordenadas;

import java.util.Date;

@Data
public class HechoProxy {
    private Long id;
    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Coordenadas coordenadas;
    private Date fechaHecho;
    private Date fechaCarga;
    private Date fechaActualizacion;
    private CargaOrigen cargaOrigen = CargaOrigen.PROXY;
}
