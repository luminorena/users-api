package rest.api.configs.database;

import org.springframework.boot.autoconfigure.liquibase.LiquibaseProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(LiquibaseProperties.class)
public class AppConfig {

    @Bean
    public DbConnectionProvider dbConnectionProvider(LiquibaseProperties liquibaseProperties) {
        return new DbConnectionProvider(
                liquibaseProperties.getUrl(),
                liquibaseProperties.getUser(),
                liquibaseProperties.getPassword()
        );
    }
}





