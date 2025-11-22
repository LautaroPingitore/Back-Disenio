package agregacion.models.dto.input.hechosInput;

import agregacion.models.dto.LugarDTO;
import lombok.Data;

import java.sql.Date;

@Data
public class HechoEstaticaInputDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private LugarDTO lugar;
    private Date fechaAcontecimiento;
    private Date fechaCarga;
}
