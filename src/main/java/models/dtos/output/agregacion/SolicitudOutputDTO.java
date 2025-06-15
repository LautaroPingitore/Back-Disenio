package models.dtos.output.agregacion;

import com.fasterxml.jackson.annotation.JsonInclude;
import models.dtos.output.HechoOutputDTO;
import models.entities.Agregacion.EstadoSolicitud;

import lombok.Data;
import models.entities.Agregacion.SolicitudEliminacion;


@Data
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class SolicitudOutputDTO {
    private Long id;
    private String justificacion;
    private HechoOutputDTO hecho;
    private EstadoSolicitud estado;
   // private String fechaCreacion;
    //private String fechaResolucion;


    public static SolicitudOutputDTO toOutputDTOSolicitud(SolicitudEliminacion solicitud) {
        SolicitudOutputDTO solicitudOutputDTO = new SolicitudOutputDTO();
        solicitudOutputDTO.setId(solicitud.getId());
        solicitudOutputDTO.setJustificacion(solicitud.getJustificacion());
        solicitudOutputDTO.setEstado(solicitud.getEstado());

        HechoOutputDTO hechoOutputDTO = HechoOutputDTO.toOutputDTO(solicitud.getHecho());
        solicitudOutputDTO.setHecho(hechoOutputDTO);
        return solicitudOutputDTO;

    }
}
