package applications;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// TODO: Que lo serrores se tiren como Mono.error y no como throw new error
@SpringBootApplication
public class HechoApplication {
    public static void main(String[] args) {
        SpringApplication.run(HechoApplication.class, args);
    }
}