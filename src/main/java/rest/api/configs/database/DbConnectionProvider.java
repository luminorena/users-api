package rest.api.configs.database;

import com.zaxxer.hikari.HikariDataSource;
import liquibase.integration.spring.SpringLiquibase;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import rest.api.configs.props.LiquibaseProperties;


import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DriverManager;

@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(LiquibaseProperties.class)
public class DbConnectionProvider {

    private final String url;
    private final String user;
    private final String password;

    @Bean
    public Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Bean
    public SpringLiquibase liquibase(LiquibaseProperties props) {
        SpringLiquibase liquibase = new SpringLiquibase();
        liquibase.setChangeLog(props.getChangeLog());
        liquibase.setDataSource(dataSource());
        liquibase.setDefaultSchema(props.getDefaultSchema());
        liquibase.setLiquibaseSchema(props.getLiquibaseSchema());
        return liquibase;
    }

    @Bean
    public DataSource dataSource() {
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setJdbcUrl(url);
        dataSource.setUsername(user);
        dataSource.setPassword(password);
        dataSource.setDriverClassName("org.postgresql.Driver");
        return dataSource;
    }
}





