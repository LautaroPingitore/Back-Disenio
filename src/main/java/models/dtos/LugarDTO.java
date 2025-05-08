package models.dtos;

import lombok.Data;

@Data
public class LugarDTO {
    private double latitud;
    private double longitud;
    private Long idPais;
}