package models.entities;

import lombok.Data;

import java.util.List;
import java.util.Optional;

@Data
public class SolicitudCambio {
    private Long id;
    private Long idHecho;
    private Optional<String> titulo;
    private Optional<String> descripcion;
    private Optional<Long> idCategoria;
    private Optional<Lugar> lugar;
    private Optional<String> fechaAcontecimiento;
    private Optional<List<Long>> idEtiquetas;
    private Optional<List<String>> multimedia;


    public SolicitudCambio(Long idHecho, String titulo, String descripcion, Long idCategoria, Lugar lugar, String fechaAcontecimiento, List<Long> idEtiquetas, List<String> multimedia) {
        this.idHecho = idHecho;
        this.titulo = Optional.ofNullable(titulo);
        this.descripcion = Optional.ofNullable(descripcion);
        this.idCategoria = Optional.ofNullable(idCategoria);
        this.lugar = Optional.ofNullable(lugar);
        this.fechaAcontecimiento = Optional.ofNullable(fechaAcontecimiento);
        this.idEtiquetas = Optional.ofNullable(idEtiquetas);
        this.multimedia = Optional.ofNullable(multimedia);
    }


}
