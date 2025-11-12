package agregacion.models.dto.input.hechosInput;

import agregacion.models.dto.LugarDTO;
import agregacion.models.dto.MultimediaDTO;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class HechoDinamicaInputDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private LugarDTO lugar;
    private Date fechaAcontecimiento;
    private Date fechaCarga;
    private List<MultimediaDTO> multimedia;
    private Long idUsuario;
    private Boolean anonimo;
    private Boolean nuevo;
}
