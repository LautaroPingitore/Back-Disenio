package estadisticas.controllers;

import estadisticas.services.IEstadisticaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/estadisticas")
public class EstadisticaController {
    private IEstadisticaService estadisticaService;

    public EstadisticaController (IEstadisticaService estadisticaService) {
        this.estadisticaService = estadisticaService;
    }

    // TODO: Pueda devolver las distintas estadisticas

    @PostMapping("/hechos")
    public void recibirHechos() {
        // TODO: Haria un llamado a 4 metodos del service
    }

    @PostMapping("/spam")
    public void recibirSpam() {
        // TODO: Haria un llamado a 1 metodo del service
    }

    // Se podria tener un id por tabla y que aca se reciba el id de dicha tabla o ninguna para exportar todo
    @GetMapping("/exportarCsv")
    public void exportarTodo() {
        // TODO
    }
}
