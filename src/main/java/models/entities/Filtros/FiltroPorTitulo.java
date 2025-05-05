package models.entities.Filtros;

import models.entities.Hecho;
import models.entities.TituloHecho;

public class FiltroPorTitulo implements FiltroHecho {

    private TituloHecho titulo;

    public FiltroPorTitulo(TituloHecho titulo) {
        this.titulo = titulo;
    }

    @Override
    public Boolean cumpleConElFiltro(Hecho hecho) {
        return hecho.getTitulo().getNombre().equals(this.titulo.getNombre());
    }
}
