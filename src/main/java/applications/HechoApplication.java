package applications;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
        "applications",
        "controllers",
        "services",
        "models",
        "exceptions",
        "schedulers"
})
public class HechoApplication {
    public static void main(String[] args) {
        SpringApplication.run(HechoApplication.class, args);
    }
}