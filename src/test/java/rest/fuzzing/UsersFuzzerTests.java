package rest.fuzzing;

import com.code_intelligence.jazzer.api.FuzzedDataProvider;
import com.code_intelligence.jazzer.junit.FuzzTest;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ExtendWith(SpringExtension.class)
public class UsersFuzzerTests {

    @Autowired
    private MockMvc mockMvc;

    @TestConfiguration
    static class MockMvcConfig {

        @Autowired
        private WebApplicationContext webApplicationContext;

        @Bean
        public MockMvc mockMvc() {
            return MockMvcBuilders
                    .webAppContextSetup(webApplicationContext)
                    .build();
        }
    }

    @FuzzTest
    @Disabled
    public void fuzzGetUser(FuzzedDataProvider data) throws Exception {
        int id = data.consumeInt(1, 1_000_000);
        mockMvc.perform(get("/user/{id}", id));
    }
}

