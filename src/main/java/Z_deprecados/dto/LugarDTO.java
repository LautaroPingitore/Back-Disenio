package Z_deprecados.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LugarDTO {
    @NotNull
    private double latitud;

    @NotNull
    private double longitud;

    @NotNull
    private String pais;
}