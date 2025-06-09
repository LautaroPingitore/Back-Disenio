package models.entities.Commons;

import lombok.Data;

@Data
public class Ciudad {
    private Long id;
    private String nombre;
    private Pais paisOrigen;

    public Ciudad(String nombre, Pais paisOrigen) {
        this.nombre = nombre;
        this.paisOrigen = paisOrigen;
    }
}
