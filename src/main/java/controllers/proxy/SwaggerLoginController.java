package controllers.proxy;

import models.dtos.input.proxy.SwaggerUserInputDTO;
import models.dtos.response.SwaggerResponse;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import services.proxy.ISwaggerLoginService;

@Profile("Proxy")
@RestController
@RequestMapping("/api/login")
public class SwaggerLoginController {
    private ISwaggerLoginService swaggerLoginService;

    public SwaggerLoginController(ISwaggerLoginService swaggerLoginService) {
        this.swaggerLoginService = swaggerLoginService;
    }

    @GetMapping("/health")
    public String health() {
        return "Coleccion Controller is up and running!";
    }

    public Mono<SwaggerResponse> login(
            @RequestParam String username,
            @RequestParam String password
    ) {
        SwaggerUserInputDTO user = new SwaggerUserInputDTO(username, password);
        return this.swaggerLoginService.login(user);
    }
}
