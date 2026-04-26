package org.example;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "app.greeting.prefix=Welcome"
)
class InlinePropertiesIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void shouldUseInlinePropertyWithoutPropertiesFile() {
        String response = restTemplate.getForObject("http://localhost:" + port + "/greet/Ana", String.class);

        assertThat(response).isEqualTo("Welcome, Ana!");
    }
}
