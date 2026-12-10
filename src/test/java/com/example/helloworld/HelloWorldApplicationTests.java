package com.example.helloworld;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HelloWorldApplicationTests {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void contextLoads() {
    }

    @Test
    void helloEndpointResolvesFullNameFromDatabaseEndToEnd() {
        ResponseEntity<String> response = restTemplate.getForEntity("/hello?name=Kishaun", String.class);

        assertThat(response.getBody()).isEqualTo("Hello, Kishaunjith Senthiljith!");
    }
}
