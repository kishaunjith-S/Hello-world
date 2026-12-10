package com.example.helloworld;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HelloController.class)
class HelloControllerWebTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private GreetingService greetingService;

    @Test
    void helloEndpointReturnsDefaultGreeting() throws Exception {
        when(greetingService.resolveName("World")).thenReturn("World");

        mockMvc.perform(get("/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello, World!"));
    }

    @Test
    void helloEndpointReturnsResolvedFullNameForMappedShortName() throws Exception {
        when(greetingService.resolveName("Kishaun")).thenReturn("Kishaunjith Senthiljith");

        mockMvc.perform(get("/hello").param("name", "Kishaun"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello, Kishaunjith Senthiljith!"));
    }
}
