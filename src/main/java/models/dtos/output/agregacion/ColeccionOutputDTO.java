package models.dtos.output.agregacion;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import models.dtos.output.HechoOutputDTO;
import models.entities.Agregacion.Coleccion;

import java.util.ArrayList;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ColeccionOutputDTO {
    private String titulo;
    private String descripcion;
    private String idColeccion;
    private List<HechoAgregacionOutputDTO> hechos;

    public static ColeccionOutputDTO toOutputDTO(Coleccion coleccion) {
        ColeccionOutputDTO coleccionOutputDTO = new ColeccionOutputDTO();

        coleccionOutputDTO.setIdColeccion(coleccion.getId());
        coleccionOutputDTO.setTitulo(coleccion.getTitulo());
        coleccionOutputDTO.setDescripcion(coleccion.getDescripcion());

        coleccionOutputDTO.setHechos(new ArrayList<>());
        coleccion.getHechos().forEach(hecho -> {
            var hechoOutputDTO = HechoAgregacionOutputDTO.toOutputDTO(hecho);
            coleccionOutputDTO.getHechos().add(hechoOutputDTO);
        });

        return coleccionOutputDTO;
    }
}
