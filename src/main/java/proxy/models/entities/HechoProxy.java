package proxy.models.entities;

import lombok.Data;
import agregacion.models.entities.CargaOrigen;
import Z_deprecados.entities.Categoria;
import Z_deprecados.entities.Coordenadas;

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
