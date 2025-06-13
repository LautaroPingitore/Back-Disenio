package models.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import models.entities.Commons.Multimedia;

@Data
public class MultimediaDTO {
    @NotNull
    private String url;
    @NotNull
    private String descripcion;

    public static MultimediaDTO toOutputDTO(Multimedia multimedia) {
        MultimediaDTO dto = new MultimediaDTO();
        dto.setUrl(multimedia.getUrl());
        dto.setDescripcion(multimedia.getDescripcion());
        return dto;
    }
}
