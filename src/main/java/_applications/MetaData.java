package _applications;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
@EntityScan(basePackages = {
        "estatica.models.entities",
        "proxy.models.entities"
})
@ComponentScan(basePackages = {
        "_applications",
        "_exceptions",
        "_configs",
        "_filters",
        "agregacion",
        "dinamica",
        "estadisticas",
        "estatica",
        "proxy",
        "utils"
})
public class MetaData {
    public static void main(String[] args) {
        SpringApplication.run(MetaData.class, args);
    }
}