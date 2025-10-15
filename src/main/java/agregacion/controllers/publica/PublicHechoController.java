package agregacion.controllers.publica;

import agregacion.services.IHechoService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/agre/hechos")
public class PublicHechoController {
    private IHechoService hechoService;

    public PublicHechoController(IHechoService hechoService) {
        this.hechoService = hechoService;
    }

    @GetMapping("/health")
    public String health() {
        return "Hecho Controller is up and running!";
    }

    @GetMapping
    public ResponseEntity<?> getHechos(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size
    ) {
        Pageable paginacion = PageRequest.of(page - 1, size);
        var hechos = this.hechoService.getHechos(paginacion);
        return ResponseEntity.status(HttpStatus.OK).body(hechos);
    }
}
