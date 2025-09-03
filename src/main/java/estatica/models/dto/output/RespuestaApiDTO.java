package estatica.models.dto.output;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class RespuestaApiDTO {
    @JsonProperty("provincia_id")
    private String provinciaId;
    @JsonProperty("provincia_nombre")
    private String provincia;

    @JsonProperty("departamento_id")
    private String ciudadId;
    @JsonProperty("departamento_nombre")
    private String ciudad;

    @JsonProperty("gobierno_local_id")
    private String localidadId;
    @JsonProperty("gobierno_local_nombre")
    private String localidad;
}
