package entities;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Categoria {
    private String nombre;
    private static List<Categoria> categorias = new ArrayList<>();

    private Categoria(String nombre) {
        this.nombre = nombre;
    }

    public static Categoria obtenerCategoria(String nombreCategoria) {
        for (Categoria categoria : categorias) {
            if (categoria.getNombre().equalsIgnoreCase(nombreCategoria)) {
                return categoria;
            }
        }
        Categoria nuevaCategoria = new Categoria(nombreCategoria);
        categorias.add(nuevaCategoria);
        return nuevaCategoria;
    }

}
