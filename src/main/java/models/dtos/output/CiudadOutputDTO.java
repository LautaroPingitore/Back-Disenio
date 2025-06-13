package models.dtos.output;

import lombok.Data;
import models.entities.Commons.Ciudad;

@Data
public class CiudadOutputDTO {
    private Long id;
    private String paisOrigen;
    private String nombre;

    public static CiudadOutputDTO toOutputDTO(Ciudad ciudad) {
        CiudadOutputDTO ciudadOutputDTO = new CiudadOutputDTO();
        ciudadOutputDTO.setId(ciudad.getId());
        ciudadOutputDTO.setPaisOrigen(ciudad.getPaisOrigen().getNombre());
        ciudadOutputDTO.setNombre(ciudad.getNombre());

        return ciudadOutputDTO;
    }
}
