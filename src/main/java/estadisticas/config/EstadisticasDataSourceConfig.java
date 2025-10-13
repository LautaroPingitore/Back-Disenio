package estadisticas.config;

import java.util.HashMap;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

// 1. Marca la clase como configuración y habilita transacciones
@Configuration
@EnableTransactionManagement
// 2. Especifica el paquete donde Spring debe buscar las entidades de esta DB
@EnableJpaRepositories(
        basePackages = "estadisticas.models.repositories",
        entityManagerFactoryRef = "estadisticasEntityManagerFactory",
        transactionManagerRef = "estadisticasTransactionManager"
)
// 3. Carga las propiedades especificas
@PropertySource("classpath:datasource-estadisticas.properties")
public class EstadisticasDataSourceConfig {

    @Autowired
    private Environment env;

    // A. Configuración del DataSource (Origen de Datos)
    @Bean
    public DataSource estadisticasDataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName(env.getProperty("estadisticas.datasource.driver-class-name"));
        dataSource.setUrl(env.getProperty("estadisticas.datasource.url"));
        dataSource.setUsername(env.getProperty("estadisticas.datasource.username"));
        dataSource.setPassword(env.getProperty("estadisticas.datasource.password"));
        return dataSource;
    }

    // B. Configuración del EntityManagerFactory
    @Bean
    public LocalContainerEntityManagerFactoryBean estadisticasEntityManagerFactory() {
        LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(estadisticasDataSource());
        em.setPackagesToScan("estadisticas.models.entities");

        HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        em.setJpaVendorAdapter(vendorAdapter);

        // Configuración de Hibernate
        HashMap<String, Object> properties = new HashMap<>();
        properties.put("hibernate.hbm2ddl.auto", env.getProperty("estadisticas.jpa.hibernate.ddl-auto"));
        properties.put("hibernate.show_sql", env.getProperty("estadisticas.jpa.show-sql"));
        properties.put("hibernate.dialect", env.getProperty("estadisticas.jpa.database-platform"));

        em.setJpaPropertyMap(properties);
        return em;
    }

    // C. Configuración del TransactionManager
    @Bean
    public PlatformTransactionManager estadisticasTransactionManager() {
        JpaTransactionManager transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(estadisticasEntityManagerFactory().getObject());
        return transactionManager;
    }
}