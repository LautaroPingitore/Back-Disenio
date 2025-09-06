package agregacion.models.entities.Consenso;

import agregacion.models.entities.HechoAgregacion;

import java.util.List;

public class MayoriaSimple extends ConsensoBasico {
    public MayoriaSimple(Integer cantFuentes) {
        super(cantFuentes);
    }

    @Override
    protected Boolean metodoVerificacion(List<HechoAgregacion> lista) {
        return lista.size() >= (int) Math.floor(this.cantFuentes / 2.0);
    }

    @Override
    public String getString() {
        return "Curacion Mayoria Simple";
    }
}
