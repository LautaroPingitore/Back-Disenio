package agregacion.services;

import agregacion.models.dto.input.hechosInput.HechoDinamicaInputDTO;
import agregacion.models.dto.input.hechosInput.HechoEstaticaInputDTO;
import agregacion.models.dto.input.hechosInput.HechoProxyInputDTO;

import java.util.List;

public interface IHechoService {
    public void crearHechoDinamica(HechoDinamicaInputDTO hecho);
    public void crearHechosEstatica(List<HechoEstaticaInputDTO> hechos);
    public void crearHechosProxy(List<HechoProxyInputDTO> hechos);
}
