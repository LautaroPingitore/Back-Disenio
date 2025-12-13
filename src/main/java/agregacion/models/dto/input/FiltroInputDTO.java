package agregacion.models.dto.input;

import lombok.Data;
import _exceptions.validators.FormatoFecha;
import _exceptions.validators.ValidEnumNombre;

import java.util.Optional;

@Data
public class FiltroInputDTO {
    private Optional<String> idColeccion;
    private Optional<String> categoria;
    @FormatoFecha
    private Optional<String> fechaInicio;
    @FormatoFecha
    private Optional<String> fechaFin;
    private Optional<String> localidad;
    private Optional<String> ciudad;
    private Optional<String> provincia;
    private Optional<String> cargaOrigen;
    private Optional<Long> misHechos;
    private Boolean busquedaCurada;

    public FiltroInputDTO(String idColeccion, String categoria, String fechaInicio, String fechaFin, String localidad, String ciudad, String provincia, String cargaOrigen, Long misHechos,Boolean busquedaCurada) {
        this.idColeccion = Optional.ofNullable(idColeccion);
        this.categoria = Optional.ofNullable(categoria);
        this.fechaInicio = Optional.ofNullable(fechaInicio);
        this.fechaFin = Optional.ofNullable(fechaFin);
        this.localidad = Optional.ofNullable(localidad);
        this.ciudad = Optional.ofNullable(ciudad);
        this.provincia = Optional.ofNullable(provincia);
        this.cargaOrigen = Optional.ofNullable(cargaOrigen);
        this.misHechos = Optional.ofNullable(misHechos);
        this.busquedaCurada = busquedaCurada;
    }
}
