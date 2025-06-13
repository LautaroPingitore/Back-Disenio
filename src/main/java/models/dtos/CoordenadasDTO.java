package models.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import models.entities.Commons.Coordenadas;

@Data
public class CoordenadasDTO {
    @NotNull
    private Long latitud;
    @NotNull
    private Long longitud;

    public static CoordenadasDTO toDTO(Coordenadas coordenadas) {
        CoordenadasDTO dto = new CoordenadasDTO();
        dto.setLatitud(coordenadas.getLatitud());
        dto.setLongitud(coordenadas.getLongitud());
        return dto;
    }
}
