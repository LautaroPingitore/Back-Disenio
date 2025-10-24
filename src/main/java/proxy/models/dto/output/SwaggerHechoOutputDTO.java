package proxy.models.dto.output;

import lombok.Data;
import proxy.models.entities.HechoProxy;

import java.util.Date;

@Data
public class SwaggerHechoOutputDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double latitud;
    private Double longitud;
    private Date fecha_hecho;
    private Date created_at;
    private Date updated_at;

    public static SwaggerHechoOutputDTO from(HechoProxy h) {
        SwaggerHechoOutputDTO dto = new SwaggerHechoOutputDTO();
        dto.setId(h.getId());
        dto.setTitulo(h.getTitulo());
        dto.setDescripcion(h.getDescripcion());
        dto.setCategoria(h.getCategoria());
        dto.setLatitud(h.getCoordenadas().getLatitud());
        dto.setLongitud(h.getCoordenadas().getLongitud());
        dto.setFecha_hecho(h.getFechaHecho());
        dto.setCreated_at(h.getFechaCarga());
        dto.setUpdated_at(h.getFechaActualizacion());
        return dto;
    }
}
