package Z_deprecados.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import Z_deprecados.entities.Coordenadas;

@Data
public class CoordenadasDTO {
    @NotNull
    private Double latitud;
    @NotNull
    private Double longitud;

    public static CoordenadasDTO toDTO(Coordenadas coordenadas) {
        CoordenadasDTO dto = new CoordenadasDTO();
        dto.setLatitud(coordenadas.getLatitud());
        dto.setLongitud(coordenadas.getLongitud());
        return dto;
    }
}
