package Z_deprecados.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LugarDTO {
    private String localidad;
    private String ciudad;
    private String provincia;
}