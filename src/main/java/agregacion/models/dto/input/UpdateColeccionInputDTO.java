package agregacion.models.dto.input;

import jakarta.validation.Valid;
import lombok.Data;
import _exceptions.validators.AlMenosUnAtributo;

import java.util.List;

@Data
@AlMenosUnAtributo(campos = {"titulo", "descripcion", "criterios", "fuentes", "metodoConsenso"})
public class UpdateColeccionInputDTO {

    private String titulo;

    private String descripcion;

    private List<String> fuentes;

    @Valid
    private CriterioPertenenciaInputDTO criterios;

    private String metodoConsenso;
}
