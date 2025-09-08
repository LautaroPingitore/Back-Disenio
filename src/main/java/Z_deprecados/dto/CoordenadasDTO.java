package Z_deprecados.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CoordenadasDTO {
    @NotNull
    private Double latitud;
    @NotNull
    private Double longitud;

}
