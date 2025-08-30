package dinamica.models.dto.input;

import dinamica.models.dto.DMultimediaDTO;
import lombok.Data;
import _exceptions.validators.AlMenosUnAtributo;
import _exceptions.validators.FormatoFecha;

import java.util.ArrayList;
import java.util.List;

@Data
@AlMenosUnAtributo
public class SolicitudCambioInputDTO {

    private String titulo = null;
    private String descripcion = null;
    private String categoria = null;
    private DCiudadInputDTO ciudad = null;
    @FormatoFecha
    private String fechaAcontecimiento = null;

    private List<String> etiquetas = new ArrayList<>();
    private List<DMultimediaDTO> archivosMultimedia = new ArrayList<>();
}