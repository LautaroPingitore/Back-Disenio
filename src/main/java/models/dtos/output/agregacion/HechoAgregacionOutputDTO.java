package models.dtos.output.agregacion;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import models.dtos.CoordenadasDTO;
import models.dtos.MultimediaDTO;
import models.dtos.output.CiudadOutputDTO;
import models.entities.Agregacion.HechoAgregacion;
import models.entities.Commons.Etiqueta;

import java.util.Date;
import java.util.List;

@Data
public class HechoAgregacionOutputDTO {
    private Long idHecho;
    private String titulo;
    private String descripcion;
    private String categoria;
    private CoordenadasDTO coordenadas;
    private CiudadOutputDTO ciudad;
    private Date fechaAcontecimiento;
    private Date fechaCarga;
    private String tipoHecho;
    private List<String> etiquetas;
    private List<MultimediaDTO> multimedia;
    private String cargaOrigen;
    private List<String> coleccionesEnLasQueEsta;

    public static HechoAgregacionOutputDTO toOutputDTO(HechoAgregacion hecho) {
        HechoAgregacionOutputDTO hechoAgregacionOutputDTO = new HechoAgregacionOutputDTO();
        hechoAgregacionOutputDTO.setIdHecho(hecho.getId());
        hechoAgregacionOutputDTO.setTitulo(hecho.getTitulo());
        hechoAgregacionOutputDTO.setDescripcion(hecho.getDescripcion());
        hechoAgregacionOutputDTO.setCategoria(hecho.getCategoria().getNombre());

        if(hecho.getCoordenadas() != null) {
            hechoAgregacionOutputDTO.setCoordenadas(CoordenadasDTO.toDTO(hecho.getCoordenadas()));
        }
        if(hecho.getCiudad() != null) {
            hechoAgregacionOutputDTO.setCiudad(CiudadOutputDTO.toOutputDTO(hecho.getCiudad()));
        }

        hechoAgregacionOutputDTO.setFechaAcontecimiento(hecho.getFechaAcontecimiento());
        hechoAgregacionOutputDTO.setFechaCarga(hecho.getFechaCarga());
        hechoAgregacionOutputDTO.setTipoHecho(hecho.getTipoHecho().getTipoHecho());

        if(hecho.getEtiquetas() != null && !hecho.getEtiquetas().isEmpty()) {
            hechoAgregacionOutputDTO.setEtiquetas(hecho.getEtiquetas().stream().map(Etiqueta::getNombre).toList());
        }
        if(hecho.getMultimedia() != null && !hecho.getMultimedia().isEmpty()) {
            hechoAgregacionOutputDTO.setMultimedia(hecho.getMultimedia().stream().map(MultimediaDTO::toOutputDTO).toList());
        }

        hechoAgregacionOutputDTO.setCargaOrigen(hecho.getCargaOrigen().toString());
        hechoAgregacionOutputDTO.setColeccionesEnLasQueEsta(hecho.getColeccionesEnLasQueEsta());

        return hechoAgregacionOutputDTO;
    }
}
