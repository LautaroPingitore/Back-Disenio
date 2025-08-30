package agregacion.models.entities;

import agregacion.models.entities.Consenso.ModoNavegacion;
import Z_deprecados.entities.Categoria;
import Z_deprecados.entities.Pais;

import java.util.Date;
import java.util.Optional;

public class FiltroHecho {
    private final Optional<Categoria> categoria;
    private final Optional<Date> fechaInicio;
    private final Optional<Date> fechaFin;
    private final Optional<Pais> pais;
    private final Optional<CargaOrigen> cargaOrigen;
    private final Optional<ModoNavegacion> modoNavegacion;

    public FiltroHecho(Categoria categoria, Date fechaInicio, Date fechaFin, Pais pais, CargaOrigen cargaOrigen, ModoNavegacion modoNavegacion) {
        this.categoria = Optional.ofNullable(categoria);
        this.fechaInicio = Optional.ofNullable(fechaInicio);
        this.fechaFin = Optional.ofNullable(fechaFin);
        this.pais = Optional.ofNullable(pais);
        this.cargaOrigen = Optional.ofNullable(cargaOrigen);
        this.modoNavegacion = Optional.ofNullable(modoNavegacion);
    }

    public boolean cumpleConFiltros(HechoAgregacion hecho) {
        return categoria.map(cat -> hecho.getCategoria().getNombre().equals(cat.getNombre())).orElse(true) &&
                fechaInicio.map(fi -> hecho.getFechaAcontecimiento().after(fi)).orElse(true) &&
                fechaFin.map(ff -> hecho.getFechaAcontecimiento().before(ff)).orElse(true) &&
                pais.map(p -> hecho.getCiudad().getPaisOrigen().equals(p)).orElse(true) &&
                cargaOrigen.map(c -> hecho.getCargaOrigen().equals(c)).orElse(true) &&
                modoNavegacion.map(m -> {
                    if (m.equals(ModoNavegacion.CURADA)) {
                        return hecho.getEstaConsensuado();
                    } else {
                        return true;
                    }
                }).orElse(true);
    }
}
