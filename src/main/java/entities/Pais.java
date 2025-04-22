package entities;

import lombok.Getter;

@Getter
public class Pais {
    public String nombre;

    public Pais(String nombre) {
        this.nombre = nombre;
    }
}
