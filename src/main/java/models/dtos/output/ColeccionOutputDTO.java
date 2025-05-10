package models.dtos.output;

import lombok.Data;

import java.util.List;

@Data
public class ColeccionOutputDTO {
    private String titulo;
    private String descripcion;
    private Long idColeccion;
    private List<HechoOutputDTO> hechos;

}
