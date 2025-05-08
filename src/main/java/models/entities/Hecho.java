package models.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Hecho {
    @Setter
    private long id;
    @Setter
    private String titulo;
    @Setter
    private String descripcion;
    @Setter
    private Lugar lugar;
    @Setter
    private LocalDate fechaAcontecimiento;
    @Setter
    private LocalDate fechaCarga = LocalDate.now();;
    @Setter
    private CargaOrigen cargaOrigen;
    private List<SolicitudEliminacion> solicitudesEliminacion = new ArrayList<>();
    @Setter
    private Categoria categoria;
    private Boolean estaDisponible = true;
    @Setter
    private Optional<List<String>> multimedia;
    @Setter
    private Usuario usuario;
    private List<Etiqueta> etiquetas = new ArrayList<>();

    public Hecho(String titulo, String descripcion, Categoria categoria, Lugar lugar, LocalDate fechaAcontecimiento, CargaOrigen cargaOrigen) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.lugar = lugar;
        this.fechaAcontecimiento = fechaAcontecimiento;
        this.cargaOrigen = cargaOrigen;
    }

    public void agregarSolicitudEliminacion(SolicitudEliminacion solicitud) {
        this.solicitudesEliminacion.add(solicitud);
    }

    public void eliminarSolicitudEliminacion(SolicitudEliminacion solicitud) {
        this.solicitudesEliminacion.remove(solicitud);
    }

    public void eliminarHecho() {
        this.estaDisponible = false;
    }
    
    public void agregarEtiqueta(Etiqueta etiqueta) {
        this.etiquetas.add(etiqueta);
    }

    public void eliminarEtiqueta(Etiqueta etiqueta) {
        this.etiquetas.remove(etiqueta);
    }

    @Override
    public String toString() {
        return "Titulo: " + titulo;
    }
    
}

