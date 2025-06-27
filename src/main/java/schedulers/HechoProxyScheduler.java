package schedulers;

import models.dtos.input.proxy.SwaggerUserInputDTO;
import models.dtos.output.proxy.response.SwaggerResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import services.proxy.impl.SwaggerHechoService;
import services.proxy.impl.SwaggerLoginService;

@Profile("Proxy")
@Component
public class HechoProxyScheduler {
    private static final Logger logger = LoggerFactory.getLogger(HechoProxyScheduler.class);
    private final SwaggerHechoService swaggerHechoService;
    private final SwaggerLoginService swaggerLoginService;

    public HechoProxyScheduler(SwaggerHechoService swaggerHechoService,
                               SwaggerLoginService swaggerLoginService
    ) {
        this.swaggerHechoService = swaggerHechoService;
        this.swaggerLoginService = swaggerLoginService;
    }

    @Scheduled(cron = "0 0 * * * *")
    public void actualizarHechosProxy() {
        var loginDto = new SwaggerUserInputDTO();
        loginDto.setEmail("ddsi@gmail.com");
        loginDto.setPassword("ddsi2025*");

        this.swaggerLoginService.login(loginDto)
                .flatMap(swaggerLogin -> {
                    if (swaggerLogin.getError() || swaggerLogin.getData().isEmpty()) {
                        logger.error("Error al iniciar sesión o token vacío: {}", swaggerLogin.getMessage());
                        return Mono.error(new RuntimeException("Login inválido"));
                    }
                    String token = swaggerLogin.getData().get().getAccess_token();
                    return swaggerHechoService.actualizarHechos(token);
                })
                .doOnSuccess(v -> logger.info("Actualización de hechos realizada"))
                .doOnError(e -> logger.error("Error al actualizar hechos: {}", e.getMessage()))
                .subscribe();
    }

}
