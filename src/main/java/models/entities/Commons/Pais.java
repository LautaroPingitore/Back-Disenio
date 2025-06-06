package models.entities.Commons;

import lombok.Getter;
import lombok.Setter;

@Getter
public class Pais {
    @Setter
    private Long id;
    public String nombre;

    public Pais(String nombre) {
        this.nombre = nombre;
    }
}
