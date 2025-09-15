package proxy.models.entities;

import agregacion.models.entities.CargaOrigen;
import lombok.Data;

import java.util.Date;

@Data
public class HechoProxy {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private CoordenadasP coordenadas;
    private Date fechaHecho;
    private Date fechaCarga;
    private Date fechaActualizacion;
    private CargaOrigen cargaOrigen = CargaOrigen.PROXY;
}
