package com.example.helloworld;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class HelloControllerTest {

    private final GreetingService greetingService = mock(GreetingService.class);
    private final HelloController controller = new HelloController(greetingService);

    @Test
    void returnsResolvedFullNameWhenMappingExists() {
        when(greetingService.resolveName("Kishaun")).thenReturn("Kishaunjith Senthiljith");

        assertThat(controller.hello("Kishaun")).isEqualTo("Hello, Kishaunjith Senthiljith!");
    }

    @Test
    void returnsRawNameWhenNoMappingExists() {
        when(greetingService.resolveName("World")).thenReturn("World");

        assertThat(controller.hello("World")).isEqualTo("Hello, World!");
    }
}
