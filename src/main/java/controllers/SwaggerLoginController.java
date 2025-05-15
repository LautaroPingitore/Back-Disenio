package controllers;

import models.dtos.input.SwaggerUserInputDTO;
import models.dtos.response.SwaggerLoginResponse;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import services.impl.SwaggerLoginService;

@RestController
@RequestMapping("/api/login")
public class SwaggerLoginController {
    private SwaggerLoginService swaggerLoginService;

    public SwaggerLoginController(SwaggerLoginService swaggerLoginService) {
        this.swaggerLoginService = swaggerLoginService;
    }

    public Mono<SwaggerLoginResponse> login(
            @RequestParam String username,
            @RequestParam String password
    ) {
        SwaggerUserInputDTO user = new SwaggerUserInputDTO(username, password);
        return this.swaggerLoginService.login(user);
    }
}
