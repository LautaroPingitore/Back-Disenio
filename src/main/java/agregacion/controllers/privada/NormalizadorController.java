package agregacion.controllers.privada;


import agregacion.services.INormalizadorService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/agre/priv/normalizador")
public class NormalizadorController {
    private INormalizadorService normalizadorService;

    public NormalizadorController(INormalizadorService normalizadorService) {
        this.normalizadorService = normalizadorService;
    }

    //mergea 2 categorias raiz a la primera
    @PutMapping("/mergear/{catRaiz}/{catASustituir}")
    public void mergearCategorias(@PathVariable String catRaiz,
                                  @PathVariable String catASustituir
    ) {
        this.normalizadorService.mergearStrings(catRaiz, catASustituir);
    }
}
