package models.entities;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class TituloHecho {
    public String nombre;
    private static List<TituloHecho> titulos = new ArrayList<>();

    private TituloHecho(String nombre) {
        this.nombre = nombre;
    }

    public static TituloHecho obtenerTitulo(String nombreTitulo) {
        for (TituloHecho titulo : titulos) {
            if (titulo.getNombre().equalsIgnoreCase(nombreTitulo)) {
                return titulo;
            }
        }
        TituloHecho nuevoTitulo = new TituloHecho(nombreTitulo);
        titulos.add(nuevoTitulo);
        return nuevoTitulo;
    }
}