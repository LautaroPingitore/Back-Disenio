package agregacion.controllers.privada;


import agregacion.services.ICategoriaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/agre/priv/categorias")
public class CategoriaController {

    private ICategoriaService categoriaService;
    public CategoriaController(ICategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    //mergea 2 categorias raiz a la primera
    @PutMapping("/mergear/{idCategoriaRaizPrincipal}/{idCategoriaRaizSecundaria}")
    public void mergearCategorias(@PathVariable Long idCategoriaRaizPrincipal, @PathVariable Long idCategoriaRaizSecundaria) {
        categoriaService.mergeCategorias(idCategoriaRaizPrincipal,idCategoriaRaizSecundaria );
    }
}

