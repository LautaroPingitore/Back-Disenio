package models.dtos.output;

import lombok.Data;
import models.dtos.LugarDTO;
import models.entities.Etiqueta;
import models.entities.Hecho;

import java.util.List;
import java.util.Optional;

@Data
public class HechoOutputDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private Long idCategoria;
    private LugarDTO lugar;
    private String fechaAcontecimiento;
    private String cargaOrigen;
//    private List<Long> idEtiquetas;

    private List<String> archivosMultimedia;
    private Long idUsuario;

    public static HechoOutputDTO toOutputDTO(Hecho hecho) {
        HechoOutputDTO hechoOutputDTO = new HechoOutputDTO();
        hechoOutputDTO.setId(hecho.getId());
        hechoOutputDTO.setTitulo(hecho.getTitulo());
        hechoOutputDTO.setDescripcion(hecho.getDescripcion());
        hechoOutputDTO.setIdCategoria(hecho.getCategoria().getId());
        hechoOutputDTO.setFechaAcontecimiento(hecho.getFechaAcontecimiento().toString());
        hechoOutputDTO.setCargaOrigen(hecho.getCargaOrigen().toString());
//        hechoOutputDTO.setIdEtiquetas(hecho.getEtiquetas()
//                .stream()
//                .map(Etiqueta::getId)
//                .toList());
        hechoOutputDTO.setArchivosMultimedia(hecho.getMultimedia());


        LugarDTO lugar = new LugarDTO();
        lugar.setLatitud(hecho.getLugar().getLatitud());
        lugar.setLongitud(hecho.getLugar().getLongitud());
        lugar.setPais(hecho.getLugar().getPais().getNombre());

        hechoOutputDTO.setLugar(lugar);
        return hechoOutputDTO;
    }
}
