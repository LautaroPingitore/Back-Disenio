package agregacion.models.entities.Consenso;

import agregacion.models.entities.HechoAgregacion;

import java.util.List;

public class Absoluta extends ConsensoBasico {
    public Absoluta(Integer cantFuentes) {
        super(cantFuentes);
    }

    @Override
    protected Boolean metodoVerificacion(List<HechoAgregacion> lista) {
        return lista.size() >= this.cantFuentes;
    }

    @Override
    public String getString() {return "Curacion Absoluta";}
}