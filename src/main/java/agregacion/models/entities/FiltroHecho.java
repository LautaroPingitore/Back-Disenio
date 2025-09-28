package agregacion.models.entities;

import agregacion.models.entities.Consenso.ModoNavegacion;

import java.util.Date;
import java.util.Optional;

public class FiltroHecho {
    private final Optional<CategoriaA> categoria;
    private final Optional<Date> fechaInicio;
    private final Optional<Date> fechaFin;
    private final Optional<LugarA> lugar;
    private final Optional<CargaOrigen> cargaOrigen;
    private final Optional<ModoNavegacion> modoNavegacion;

    public FiltroHecho(CategoriaA categoria, Date fechaInicio, Date fechaFin, LugarA lugar, CargaOrigen cargaOrigen, ModoNavegacion modoNavegacion) {
        this.categoria = Optional.ofNullable(categoria);
        this.fechaInicio = Optional.ofNullable(fechaInicio);
        this.fechaFin = Optional.ofNullable(fechaFin);
        this.lugar = Optional.ofNullable(lugar);
        this.cargaOrigen = Optional.ofNullable(cargaOrigen);
        this.modoNavegacion = Optional.ofNullable(modoNavegacion);
    }

    public boolean cumpleConFiltros(HechoAgregacion hecho) {
        return categoria.map(cat -> hecho.getCategoria().getNombre().equals(cat.getNombre())).orElse(true) &&
                fechaInicio.map(fi -> hecho.getFechaAcontecimiento().after(fi)).orElse(true) &&
                fechaFin.map(ff -> hecho.getFechaAcontecimiento().before(ff)).orElse(true) &&
                cargaOrigen.map(c -> hecho.getCargaOrigen().equals(c)).orElse(true) &&
                lugar.map(l -> hecho.getLugar().equals(l)).orElse(true) &&
                modoNavegacion.map(m -> {
                    if (m.equals(ModoNavegacion.CURADA)) {
                        return hecho.estaCurado();
                    } else {
                        return true;
                    }
                }).orElse(true);
    }
}
