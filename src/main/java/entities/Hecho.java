package entities;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// Seria clase abstracta
@Getter
public class Hecho {
    @Setter
    String titulo;
    @Setter
    String descripcion;
    @Setter
    String contenido;
    @Setter
    Lugar lugar;
    @Setter
    Date fechaAcontecimiento;
    @Setter
    Date fechaCarga;
    @Setter
    Origen origen;
    List<SolicitudEliminacion> solicitudesEliminacion;
    @Setter
    TipoHecho tipoHecho;

    public String titulo() {
        return titulo;
    }

    public List<SolicitudEliminacion> solicitudesEliminacion() {
        return solicitudesEliminacion;
    }

    public boolean sonIguales(Hecho h) {
        return titulo.equals(h.titulo());
    }
    public void agregarSolicitudEliminacion(SolicitudEliminacion solicitudEliminacion) {
        solicitudesEliminacion.add(solicitudEliminacion);
    }
    public void eliminarSolicitudEliminacion(SolicitudEliminacion solicitudEliminacion) {
        solicitudesEliminacion.remove(solicitudEliminacion);
    }

    public Hecho(String titulo, String descripcion, String contenido, Lugar lugar, Date fechaAcontecimiento, Date fechaCargo, Origen origen) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.contenido = contenido;
        this.lugar = lugar;
        this.fechaAcontecimiento = fechaAcontecimiento;
        this.fechaCarga = fechaCarga;
        this.origen = origen;
        this.solicitudesEliminacion = new ArrayList<SolicitudEliminacion>();
    }

    public boolean estaEliminada() {
        // Busca en la lista de solicitudes si hay al menos una aprobada
        return false;
    }

    @Override
    public String toString() {
        return "Titulo: " + titulo;
    }

}

