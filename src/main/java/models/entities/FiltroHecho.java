package models.entities;

import java.time.LocalDate;
import java.util.Optional;

public class FiltroHecho {
    private final Optional<Categoria> categoria;
    private final Optional<LocalDate> fechaInicio;
    private final Optional<LocalDate> fechaFin;
    private final Optional<Lugar> lugar;
    private final Optional<Usuario> usuario;

    public FiltroHecho(Categoria categoria, LocalDate fechaInicio, LocalDate fechaFin, Lugar lugar, Usuario usuario) {
        this.categoria = Optional.ofNullable(categoria);
        this.fechaInicio = Optional.ofNullable(fechaInicio);
        this.fechaFin = Optional.ofNullable(fechaFin);
        this.lugar = Optional.ofNullable(lugar);
        this.usuario = Optional.ofNullable(usuario);
    }

    public boolean cumpleConFiltros(Hecho hecho) {
        return categoria.map(cat -> hecho.getCategoria().getNombre().equals(cat.getNombre())).orElse(true) &&
                fechaInicio.map(fi -> hecho.getFechaAcontecimiento().isAfter(fi)).orElse(true) &&
                fechaFin.map(ff -> hecho.getFechaAcontecimiento().isBefore(ff)).orElse(true) &&
                lugar.map(l -> hecho.getLugar().equals(l)).orElse(true) &&
                usuario.map(u -> hecho.getUsuario().equals(u)).orElse(true);
    }
}
