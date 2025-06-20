package models.dtos.input.dinamica;

import lombok.Data;
import models.dtos.MultimediaDTO;
import models.dtos.input.CiudadInputDTO;
import models.dtos.validadores.AlMenosUnAtributo;
import models.dtos.validadores.FormatoFecha;

import java.util.ArrayList;
import java.util.List;

@Data
@AlMenosUnAtributo
public class SolicitudCambioInputDTO {

    private String titulo = null;
    private String descripcion = null;
    private String categoria = null;
    private CiudadInputDTO ciudad = null;
    @FormatoFecha
    private String fechaAcontecimiento = null;

    private List<String> etiquetas = new ArrayList<>();
    private List<MultimediaDTO> archivosMultimedia = new ArrayList<>();
}