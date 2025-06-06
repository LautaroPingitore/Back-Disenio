package models.entities.Agregacion;

import models.entities.Commons.CargaOrigen;
import models.entities.Commons.Categoria;
import models.entities.Commons.Pais;
import models.entities.Hecho;

import java.time.LocalDate;
import java.util.Optional;

public class FiltroHecho {
    private final Optional<Categoria> categoria;
    private final Optional<LocalDate> fechaInicio;
    private final Optional<LocalDate> fechaFin;
    private final Optional<Pais> pais;
    private final Optional<CargaOrigen> cargaOrigen;

    public FiltroHecho(Categoria categoria, LocalDate fechaInicio, LocalDate fechaFin, Pais pais, CargaOrigen cargaOrigen) {
        this.categoria = Optional.ofNullable(categoria);
        this.fechaInicio = Optional.ofNullable(fechaInicio);
        this.fechaFin = Optional.ofNullable(fechaFin);
        this.pais = Optional.ofNullable(pais);
        this.cargaOrigen = Optional.ofNullable(cargaOrigen);
    }

    public boolean cumpleConFiltros(Hecho hecho) {
        return categoria.map(cat -> hecho.getCategoria().getNombre().equals(cat.getNombre())).orElse(true) &&
                fechaInicio.map(fi -> hecho.getFechaAcontecimiento().isAfter(fi)).orElse(true) &&
                fechaFin.map(ff -> hecho.getFechaAcontecimiento().isBefore(ff)).orElse(true) &&
                pais.map(p -> hecho.getLugar().getPais().equals(p)).orElse(true) &&
                cargaOrigen.map(c -> hecho.getCargaOrigen().equals(c)).orElse(true);
    }
}
