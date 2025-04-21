package entities;

import entities.utils.ParseFecha;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
public class Hecho {
    @Setter
    private TituloHecho titulo;
    @Setter
    private String descripcion;
    @Setter
    private Lugar lugar;
    @Setter
    private LocalDate fechaAcontecimiento;
    @Setter
    private LocalDate fechaCarga;
    @Setter
    private CargaOrigen cargaOrigen;
    private List<SolicitudEliminacion> solicitudesEliminacion = new ArrayList<>();
    @Setter
    private Categoria categoria;
    private Boolean estaDisponible;
    private String multimedia;
    @Setter
    private Usuario usuario;

    public Hecho(TituloHecho titulo, String descripcion, String categoria, Lugar lugar, LocalDate fechaAcontecimiento, CargaOrigen cargaOrigen) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = Categoria.obtenerCategoria(categoria);
        this.lugar = lugar;
        this.fechaAcontecimiento = fechaAcontecimiento;
        this.fechaCarga = LocalDate.now();
        this.cargaOrigen = cargaOrigen;
        this.estaDisponible = false;
    }

    public boolean sonIguales(Hecho h) {
        return titulo.equals(h.getTitulo());
    }

    public void agregarSolicitudEliminacion(SolicitudEliminacion solicitudEliminacion) {
        solicitudesEliminacion.add(solicitudEliminacion);
    }

    public void eliminarSolicitudEliminacion(SolicitudEliminacion solicitudEliminacion) {
        solicitudesEliminacion.remove(solicitudEliminacion);
    }

    public void eliminarHecho() {
        this.estaDisponible = false;
    }


    @Override
    public String toString() {
        return "Titulo: " + titulo;
    }

}

