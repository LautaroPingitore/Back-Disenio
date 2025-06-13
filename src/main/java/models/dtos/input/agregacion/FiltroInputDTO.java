package models.dtos.input.agregacion;

import lombok.Data;

import java.util.Optional;

@Data
public class FiltroInputDTO {
    private Optional<Long> idCategoria;
    private Optional<String> fechaInicio;
    private Optional<String> fechaFin;
    private Optional<Long> idPais;
    private Optional<String> cargaOrigen;

    public FiltroInputDTO(Long idCategoria, String fechaInicio, String fechaFin, Long idPais, String cargaOrigen) {
        this.idCategoria = Optional.ofNullable(idCategoria);
        this.fechaInicio = Optional.ofNullable(fechaInicio);
        this.fechaFin = Optional.ofNullable(fechaFin);
        this.idPais = Optional.ofNullable(idPais);
        this.cargaOrigen = Optional.ofNullable(cargaOrigen);
    }
}
