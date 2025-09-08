package com.tuapp.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class DatabaseConfig {

    @Bean(name = "agregacionDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.agregacion")
    public DataSource agregacionDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "dinamicaDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.dinamica")
    public DataSource dinamicaDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "estadisticasDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.estadisticas")
    public DataSource estadisticasDataSource() {
        return DataSourceBuilder.create().build();
    }
}
