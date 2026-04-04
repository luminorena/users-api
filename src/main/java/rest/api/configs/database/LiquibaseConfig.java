package rest.api.configs.database;

import liquibase.Liquibase;
import liquibase.database.Database;
import liquibase.database.DatabaseFactory;
import liquibase.database.jvm.JdbcConnection;
import liquibase.resource.ClassLoaderResourceAccessor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import rest.api.configs.props.LiquibaseProperties;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

@Configuration
@RequiredArgsConstructor
public class LiquibaseConfig {

    private final LiquibaseProperties liquibaseProperties;

    public void createSchemaIfNotExists() {
        try (Connection connection = getConnection()) {
            try (Statement stmt = connection.createStatement()) {
                stmt.execute("CREATE SCHEMA IF NOT EXISTS \"" + liquibaseProperties.getLiquibaseSchema() + "\"");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при создании схемы liquibase", e);
        }
    }

    public void update() {
        createSchemaIfNotExists();
        try (Connection connection = getConnection()) {
            Database database = DatabaseFactory.getInstance()
                    .findCorrectDatabaseImplementation(new JdbcConnection(connection));

            database.setLiquibaseSchemaName(liquibaseProperties.getLiquibaseSchema());
            database.setDefaultSchemaName(liquibaseProperties.getDefaultSchema());

            Liquibase liquibase = new Liquibase(
                    liquibaseProperties.getChangeLog(),
                    new ClassLoaderResourceAccessor(),
                    database);

            liquibase.update("");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Ошибка при обновлении базы через Liquibase", e);
        }
    }

    public Connection getConnection() {
        try {
            return DriverManager.getConnection(liquibaseProperties.getUrl(),
                    liquibaseProperties.getUser(),
                    liquibaseProperties.getPassword());
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Ошибка при открытии соединения с базой", e);
        }
    }
}
