package entities;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// Seria clase abstracta
@Getter
public class Hecho {
    @Setter
    private String titulo;
    @Setter
    private String descripcion;
    @Setter
    private String contenido;
    @Setter
    private Lugar lugar;
    @Setter
    private LocalDate fechaAcontecimiento;
    @Setter
    private LocalDate fechaCarga;
    @Setter
    private Origen origen;
    private List<SolicitudEliminacion> solicitudesEliminacion;
    @Setter
    private TipoHecho tipoHecho;
    @Setter
    private Categoria categoria;
    @Setter
    private List<FiltroRespuesta> filtrosRtas;
    private Boolean estaEliminado;

    public Hecho(String titulo, String descripcion, String contenido, Lugar lugar, LocalDate fechaAcontecimiento, LocalDate fechaCargo, Origen origen) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.contenido = contenido;
        this.lugar = lugar;
        this.fechaAcontecimiento = fechaAcontecimiento;
        this.fechaCarga = fechaCarga;
        this.origen = origen;
        this.estaEliminado = false;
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
        // no debemos borrarlo ya que se quiere guardar informacion intermanete aunque este eliminado
        //this.solicitudesEliminacion = null;
        this.estaEliminado = true;
    }

    @Override
    public String toString() {
        return "Titulo: " + titulo;
    }

}

