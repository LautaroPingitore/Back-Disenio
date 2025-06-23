package models.entities.Estatica;

import lombok.Data;
import models.entities.Commons.CargaOrigen;
import models.entities.Commons.Categoria;
import models.entities.Commons.Coordenadas;

import java.util.Date;

@Data
public class HechoEstatica {
    private Long id;
    private String titulo;
    private String descripcion;
    private Categoria categoria;
    private Coordenadas coordenadas;
    private Date fechaAcontecimiento;
    private Date fechaCarga;
    private CargaOrigen cargaOrigen;

    public HechoEstatica(String titulo, String descripcion, Categoria categoria, Coordenadas coordenadas, Date fechaAcontecimiento, Date fechaCarga, CargaOrigen cargaOrigen) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.coordenadas = coordenadas;
        this.fechaAcontecimiento = fechaAcontecimiento;
        this.fechaCarga = fechaCarga;
        this.cargaOrigen = cargaOrigen;
    }
}
