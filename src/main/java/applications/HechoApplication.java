package applications;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"controllers", "services", "models", "ar.edu.utn.frba.dds"})
public class HechoApplication {

    public static void main(String[] args) {
        SpringApplication.run(HechoApplication.class, args);
    }
}
