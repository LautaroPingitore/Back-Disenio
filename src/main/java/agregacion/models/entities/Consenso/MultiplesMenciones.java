package agregacion.models.entities.Consenso;

import agregacion.models.entities.HechoAgregacion;

import java.util.List;

public class MultiplesMenciones extends ConsensoBasico {

    public MultiplesMenciones(Integer cantFuentes) {
        super(cantFuentes);
    }

    @Override
    protected Boolean metodoVerificacion(List<HechoAgregacion> lista) {
        return lista.size() >= 2;
    }

    @Override
    public String getString() {
        return "Curacion Multiples Menciones";
    }
}