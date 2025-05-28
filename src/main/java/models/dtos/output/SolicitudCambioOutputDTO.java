package models.dtos.output;

import lombok.Data;
import models.dtos.LugarDTO;
import models.entities.Etiqueta;
import models.entities.Hecho;
import models.entities.SolicitudCambio;

import java.util.List;
import java.util.Optional;


@Data
public class SolicitudCambioOutputDTO {
    private Long idHecho;
    private Long idSolicitud;
    private Optional<String> titulo;
    private Optional<String> descripcion;
    private Optional<Long> idCategoria;
    private Optional<LugarDTO> lugar;
    private Optional<String> fechaAcontecimiento;
    private Optional<List<Long>> idEtiquetas;
    private Optional<List<String>> archivosMultimedia;


    public static SolicitudCambioOutputDTO toOutputDTO(SolicitudCambio solicitud) {
        SolicitudCambioOutputDTO solicitudCambioOutputDTO = new SolicitudCambioOutputDTO();
        solicitudCambioOutputDTO.setIdHecho(solicitud.getIdHecho());
        solicitudCambioOutputDTO.setIdSolicitud(solicitud.getId());
        solicitudCambioOutputDTO.setDescripcion(solicitud.getDescripcion().describeConstable());



        solicitudCambioOutputDTO.setTitulo(solicitud.getTitulo().describeConstable());
        solicitudCambioOutputDTO.setDescripcion(solicitud.getDescripcion().describeConstable());
        solicitudCambioOutputDTO.setIdCategoria(solicitud.getIdCategoria().describeConstable());
        solicitudCambioOutputDTO.setFechaAcontecimiento(solicitud.getFechaAcontecimiento().describeConstable());
        solicitudCambioOutputDTO.setIdEtiquetas(Optional.ofNullable(solicitud.getIdEtiquetas()));
        solicitudCambioOutputDTO.setArchivosMultimedia(Optional.ofNullable(solicitud.getMultimedia()));


        LugarDTO lugar = new LugarDTO();
        lugar.setLatitud(solicitud.getLugar().getLatitud());
        lugar.setLongitud(solicitud.getLugar().getLongitud());
        lugar.setPais(solicitud.getLugar().getPais().getNombre());

        solicitudCambioOutputDTO.setLugar(Optional.of(lugar));
        return solicitudCambioOutputDTO;
    }
}
