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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers(disabledWithoutDocker = true)
@AutoConfigureMockMvc
class DeleteUserTests extends TestContainersConfig {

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
    @DisplayName("Удалить пользователя - позитивный тест")
    void deleteUserPositiveTest() throws Exception {

        mockMvc.perform(delete("/users/v1/delete/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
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
    @DisplayName("Удалить пользователя - негативный тест")
    void deleteUserNegativeTest() throws Exception {

        String test = "delete-user-test";

        mockMvc.perform(delete("/users/v1/delete/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());

        mockMvc.perform(delete("/users/v1/delete/1")
                .accept(MediaType.APPLICATION_JSON_UTF8))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(content().json(Files.readFile(TESTS_PACKAGE + "/" + test + "/response.json")));

    }
}