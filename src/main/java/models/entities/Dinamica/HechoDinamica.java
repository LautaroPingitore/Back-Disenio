package models.entities.Dinamica;

import lombok.Data;
import models.entities.Commons.*;

import java.util.Date;
import java.util.List;

@Data
public class HechoDinamica {
    private Long id;
    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Ciudad lugar;
    private Date fechaAcontecimiento;
    private Date fechaCarga;
    private TipoHecho tipoHecho;
    private List<Etiqueta> etiquetas;
    private Usuario usuario;
    private List<Multimedia> multimedia;
    private CargaOrigen cargaOrigen;
}
