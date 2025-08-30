package _applications;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "dinamica.models.repositories")
@EntityScan(basePackages = "dinamica.models.entities")
@ComponentScan(basePackages = {
        "_applications",
        "_exceptions",
        "dinamica"
})
public class HechoApplication {
    public static void main(String[] args) {
        SpringApplication.run(HechoApplication.class, args);
    }
}
