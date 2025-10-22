package agregacion.controllers.privada;

import agregacion.models.dto.input.hechosInput.HechoDinamicaInputDTO;
import agregacion.models.dto.input.hechosInput.HechoEstaticaInputDTO;
import agregacion.models.dto.input.hechosInput.HechoProxyInputDTO;
import agregacion.services.IHechoService;
import jakarta.transaction.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/agre/priv/hechos")
public class HechoController {
    private IHechoService hechoService;

    public HechoController(IHechoService hechoService) {
        this.hechoService = hechoService;
    }

    @PostMapping("/dinamica")
    @Transactional
    public void crearHechoDinamica(
            @RequestBody HechoDinamicaInputDTO hecho
    ) {
        this.hechoService.crearHechoDinamica(hecho);
    }

    @PostMapping("/estatica")
    @Transactional
    public void crearHechosEstatica(
            @RequestBody List<HechoEstaticaInputDTO> hechos
    ) {
        this.hechoService.crearHechosEstatica(hechos);
    }

    @PostMapping("/proxy")
    @Transactional
    public void crearHechosProxy(
            @RequestBody List<HechoProxyInputDTO> hecho
    ) {
        this.hechoService.crearHechosProxy(hecho);
    }
}
