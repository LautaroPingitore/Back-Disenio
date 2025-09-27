package agregacion.models.dto.input.hechosInput;

import lombok.Data;

import java.util.Date;

@Data
public class HechoProxyInputDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private Date fecha_hecho;
    private Date created_at;
    private Date updated_at;
}
