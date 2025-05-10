package models.dtos.input;

import lombok.Data;

import java.util.List;


@Data
public class ColeccionInputDTO {
    private String titulo;
    private String descripcion;
    private Long idColeccion;
    private Long idUsuario;
    private List<Long> idHechos;

}
