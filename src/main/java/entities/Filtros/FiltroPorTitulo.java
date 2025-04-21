package entities.Filtros;

import entities.Hecho;
import entities.TituloHecho;

public class FiltroPorTitulo implements FiltroHecho {

    private TituloHecho titulo;
    @Override
    public Boolean cumpleConFiltro(Hecho hecho) {
        return hecho.getTitulo().getNombre().equals(this.titulo.getNombre());
    }
}
