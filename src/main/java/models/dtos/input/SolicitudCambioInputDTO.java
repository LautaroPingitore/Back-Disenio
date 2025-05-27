package models.dtos.input;

import lombok.Data;
import models.dtos.LugarDTO;

import java.util.List;
import java.util.Optional;

@Data
public class SolicitudCambioInputDTO {

    private Optional<String> titulo;
    private Optional<String> descripcion;
    private Optional<Long> idCategoria;
    private Optional<LugarDTO> lugar;
    private Optional<String> fechaAcontecimiento;
    private Optional<List<Long>> idEtiquetas = Optional.empty();
    private Optional<List<String>> archivosMultimedia = Optional.empty();

    public boolean tieneAlMenosUnAtributo() {
        return titulo.isPresent() ||
                descripcion.isPresent() ||
                idCategoria.isPresent() ||
                lugar.isPresent() ||
                fechaAcontecimiento.isPresent() ||
                idEtiquetas.isPresent() ||
                archivosMultimedia.isPresent();
    }
}