package applications;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"controllers", "services", "models"})
public class HechoApplication {
    public static void main(String[] args) {
        SpringApplication.run(HechoApplication.class, args);
    }
}