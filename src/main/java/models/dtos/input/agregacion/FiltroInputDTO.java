package models.dtos.input.agregacion;

import lombok.Data;
import models.dtos.validadores.FormatoFecha;
import models.dtos.validadores.ValidEnumNombre;
import models.entities.Agregacion.Consenso.ModoNavegacion;

import java.util.Optional;

@Data
public class FiltroInputDTO {
    private Optional<String> categoria;
    @FormatoFecha
    private Optional<String> fechaInicio;
    @FormatoFecha
    private Optional<String> fechaFin;
    private Optional<String> pais;
    private Optional<String> cargaOrigen;
    @ValidEnumNombre(valores = {"CURADA", "IRRESTRICTA"})
    private Optional<String> modoNavegacion;

    public FiltroInputDTO(String categoria, String fechaInicio, String fechaFin, String pais, String cargaOrigen, String modoNavegacion) {
        this.categoria = Optional.ofNullable(categoria);
        this.fechaInicio = Optional.ofNullable(fechaInicio);
        this.fechaFin = Optional.ofNullable(fechaFin);
        this.pais = Optional.ofNullable(pais);
        this.cargaOrigen = Optional.ofNullable(cargaOrigen);
        this.modoNavegacion = Optional.ofNullable(modoNavegacion);
    }
}
