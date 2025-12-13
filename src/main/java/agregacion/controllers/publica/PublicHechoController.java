package agregacion.controllers.publica;

import _exceptions.NotFoundException;
import agregacion.models.dto.input.FiltroInputDTO;
import agregacion.services.IHechoService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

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

    @GetMapping("/{id}")
    public ResponseEntity<?> getHechoById(@PathVariable Long id) {
        try {
            var hecho = this.hechoService.getHechoById(id);
            return ResponseEntity.status(200).body(hecho);
        } catch (NotFoundException n) {
            return ResponseEntity.status(404).body(n.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> getHechos(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit,
            @RequestParam(required = false) String idColeccion,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String fechaInicio,
            @RequestParam(required = false) String fechaFin,
            @RequestParam(required = false) String localidad,
            @RequestParam(required = false) String ciudad,
            @RequestParam(required = false) String provincia,
            @RequestParam(required = false) String cargaOrigen,
            @RequestParam(required = false) Boolean busquedaCurada,
            @RequestParam(required = false) Long misHechos
    ) {
        if(page == null || page < 1) page = 1;
        if(limit == null || limit < 1) limit = 10;
        if(busquedaCurada == null) busquedaCurada = false;

        fechaInicio = decode(fechaInicio);
        fechaFin = decode(fechaFin);

        Pageable paginacion = PageRequest.of(page - 1, limit);

        FiltroInputDTO filtro = new FiltroInputDTO(
                idColeccion,
                categoria,
                fechaInicio,
                fechaFin,
                localidad,
                ciudad,
                provincia,
                cargaOrigen,
                misHechos,
                busquedaCurada
        );

        try {
            var pag = this.hechoService.getHechos(paginacion, filtro);
            return ResponseEntity.status(200).body(pag);
        } catch (NotFoundException n) {
            return ResponseEntity.status(404).body(n.getMessage());
        }
    }

    private String decode(String value) {
        if (value == null) return null;
        return URLDecoder.decode(value, StandardCharsets.UTF_8);
    }

    @GetMapping("/destacados")
    public ResponseEntity<?> getHechosDestacados(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit
    ) {
        if(page == null || page < 1) page = 1;
        if(limit == null || limit < 1) limit = 10;

        Pageable paginacion = PageRequest.of(page - 1, limit);
        var pag = this.hechoService.getHechosDestacados(paginacion);
        return ResponseEntity.status(HttpStatus.OK).body(pag);
    }
}
