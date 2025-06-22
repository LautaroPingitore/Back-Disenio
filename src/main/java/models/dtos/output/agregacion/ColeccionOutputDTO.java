package models.dtos.output.agregacion;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import models.dtos.output.HechoOutputDTO;
import models.entities.Agregacion.Coleccion;

import java.util.ArrayList;
import java.util.List;

@Data
public class ColeccionOutputDTO {
    private String idColeccion;
    private String titulo;
    private String descripcion;
    private CriterioPertenenciaOutputDTO criterios;
    private List<HechoAgregacionOutputDTO> hechos;

    public static ColeccionOutputDTO toOutputDTO(Coleccion coleccion) {
        ColeccionOutputDTO coleccionOutputDTO = new ColeccionOutputDTO();

        coleccionOutputDTO.setIdColeccion(coleccion.getId());
        coleccionOutputDTO.setTitulo(coleccion.getTitulo());
        coleccionOutputDTO.setDescripcion(coleccion.getDescripcion());

        coleccionOutputDTO.setCriterios(CriterioPertenenciaOutputDTO.toOutputDTO(coleccion));

        coleccionOutputDTO.setHechos(new ArrayList<>());
        coleccion.getHechos().forEach(hecho -> {
            var hechoOutputDTO = HechoAgregacionOutputDTO.toOutputDTO(hecho);
            coleccionOutputDTO.getHechos().add(hechoOutputDTO);
        });

        return coleccionOutputDTO;
    }
}
