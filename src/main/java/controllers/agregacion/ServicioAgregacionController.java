package controllers.agregacion;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/agr")
public class ServicioAgregacionController {

    @GetMapping("/health")
    public String health() {
        return "Coleccion Controller is up and running!";
    }
}
