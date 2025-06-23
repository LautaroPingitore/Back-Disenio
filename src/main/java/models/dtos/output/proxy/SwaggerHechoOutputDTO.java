package models.dtos.output.proxy;

import lombok.Data;

import java.util.Date;

@Data
public class SwaggerHechoOutputDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private String fecha_hecho;
    private Date created_at;
    private Date updated_at;
}
