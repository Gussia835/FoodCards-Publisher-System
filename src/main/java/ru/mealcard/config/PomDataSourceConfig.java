package ru.mealcard.config;

import liquibase.integration.spring.SpringLiquibase;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import jakarta.persistence.EntityManagerFactory;
import java.sql.Connection;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EntityScan(basePackages = "ru.mealcard.models.pom")
@EnableJpaRepositories(
        basePackages = "ru.mealcard.repository.pom",
        entityManagerFactoryRef = "pomEntityManagerFactory",
        transactionManagerRef = "pomTransactionManager"
)
public class PomDataSourceConfig {
    @Value("${receiver.datasource.pom.url}")
    private String url;

    @Value("${receiver.datasource.pom.username}")
    private String user;

    @Value("${receiver.datasource.pom.password}")
    private String password;

    @Value("${receiver.datasource.pom.driver-class-name}")
    private String driverName;

    @Primary
    @Bean(name = "pomDataSource")
    public DataSource dataSource() {
        return DataSourceBuilder.create()
                .driverClassName(driverName)
                .url(url)
                .username(user)
                .password(password)
                .build();
    }

    @Bean(name = "pomLiquibase")
    public SpringLiquibase pomLiquibase(@Qualifier("pomDataSource") DataSource dataSource) throws Exception {
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE SCHEMA IF NOT EXISTS pom");
        }

        SpringLiquibase liquibase = new SpringLiquibase();
        liquibase.setDataSource(dataSource);
        liquibase.setChangeLog("classpath:db/changelog/changelog-master.yaml");
        liquibase.setDefaultSchema("pom");
        liquibase.setLiquibaseSchema("pom");
        return liquibase;
    }

    @Primary
    @Bean(name = "pomEntityManagerFactory")
    @DependsOn("pomLiquibase")
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(
            EntityManagerFactoryBuilder builder,
            @Qualifier("pomDataSource") DataSource dataSource) {

        Map<String, Object> properties = new HashMap<>();
        properties.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
        properties.put("hibernate.hbm2ddl.auto", "validate");
        properties.put("hibernate.hbm2ddl.create_namespaces", "true");
        properties.put("hibernate.default_schema", "pom");

        return builder
                .dataSource(dataSource)
                .packages("ru.mealcard.models.pom")
                .persistenceUnit("pom")
                .properties(properties)
                .build();
    }

    @Primary
    @Bean(name = "pomTransactionManager")
    public PlatformTransactionManager transactionManager(
            @Qualifier("pomEntityManagerFactory") EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }
}
