package com.example.helloworld;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class HelloControllerTest {

    private final HelloController controller = new HelloController();

    @Test
    void returnsDefaultGreetingWhenNoNameGiven() {
        assertThat(controller.hello("World")).isEqualTo("Hello, World!");
    }

    @Test
    void returnsGreetingForGivenName() {
        assertThat(controller.hello("Kishaun")).isEqualTo("Hello, Kishaun!");
    }
}
