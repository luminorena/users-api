package rest.api.tests;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlConfig;
import org.springframework.test.context.jdbc.SqlGroup;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Testcontainers;
import rest.api.config.TestContainersConfig;
import rest.api.utils.Files;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers(disabledWithoutDocker = true)
@AutoConfigureMockMvc
class CreateUserTests extends TestContainersConfig {

    @Autowired
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    MockMvc mockMvc;

    private static final String TESTS_PACKAGE = "user-tests";

    @SqlGroup({
            @Sql(
                    value = {"classpath:data/data.sql"},
                    config = @SqlConfig(transactionMode = SqlConfig.TransactionMode.ISOLATED)
            ),
            @Sql(
                    value = {"classpath:data/clean.sql"},
                    executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD,
                    config = @SqlConfig(transactionMode = SqlConfig.TransactionMode.ISOLATED)
            )
    })
    @Test
    @Disabled("need fix")
    @DisplayName("Создать пользователя - позитивный тест")
    void createUserSuccessTest() throws Exception {
        String test = "create-user-test";
        mockMvc.perform(post("/users/v1/add_user")
                .contentType(MediaType.APPLICATION_JSON)
                .content(Files.readFile(TESTS_PACKAGE + "/" + test + "/request.json")))
                .andExpect(status().isCreated())
                .andDo(print())
                .andExpect(content().string("Пользователь создан успешно"));
    }

    @SqlGroup({
            @Sql(
                    value = {"classpath:data/data.sql"},
                    config = @SqlConfig(transactionMode = SqlConfig.TransactionMode.ISOLATED)
            ),
            @Sql(
                    value = {"classpath:data/clean.sql"},
                    executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD,
                    config = @SqlConfig(transactionMode = SqlConfig.TransactionMode.ISOLATED)
            )
    })
    @Test
    @Disabled("need fix")
    @DisplayName("Создать пользователя - негативный тест")
    void createUserNegativeTest() throws Exception {
        String test = "create-user-test";

        mockMvc.perform(post("/users/v1/add_user")
                .contentType(MediaType.APPLICATION_JSON)
                .content(Files.readFile(TESTS_PACKAGE + "/" + test + "/request.json")))
                .andExpect(status().isCreated())
                .andDo(print())
                .andExpect(content().string("Пользователь создан успешно"));

        mockMvc.perform(post("/users/v1/add_user")
                .contentType(MediaType.APPLICATION_JSON)
                .content(Files.readFile(TESTS_PACKAGE + "/" + test + "/request.json")))
                .andExpect(status().isConflict());

    }
}