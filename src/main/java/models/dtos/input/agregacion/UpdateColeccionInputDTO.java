package models.dtos.input.agregacion;

import jakarta.validation.Valid;
import lombok.Data;
import models.dtos.validadores.AlMenosUnAtributo;
import models.dtos.validadores.ValidEnumNombre;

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
