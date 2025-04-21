package entities.Filtros;

import entities.Hecho;

import java.time.LocalDate;

public class FiltroPorFecha implements FiltroHecho {

    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    @Override
    public Boolean cumpleConFiltro(Hecho hecho) {
        return hecho.getFechaAcontecimiento().isBefore(this.fechaFin) && hecho.getFechaAcontecimiento().isAfter(this.fechaInicio);
    }
}
