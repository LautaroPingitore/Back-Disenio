package models.entities.Filtros;

import models.entities.Hecho;

import java.time.LocalDate;

public class FiltroPorFecha implements FiltroHecho {

    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    public FiltroPorFecha(LocalDate fechaInicio, LocalDate fechaFin) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    @Override
    public Boolean cumpleConElFiltro(Hecho hecho) {
        return hecho.getFechaAcontecimiento().isBefore(this.fechaFin) && hecho.getFechaAcontecimiento().isAfter(this.fechaInicio);
    }
}
