package rest.api.configs.props;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties("spring.liquibase")
public class LiquibaseProperties {

    private String defaultSchema = "liquibase";
    private String liquibaseSchema = "liquibase";
    private String url;
    private String changeLog;
    private String user;
    private String password;
}
