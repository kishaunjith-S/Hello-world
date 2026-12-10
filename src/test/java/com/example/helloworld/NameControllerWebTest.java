package com.example.helloworld;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(NameController.class)
class NameControllerWebTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private NameMappingService nameMappingService;

    @Test
    void searchReturnsFullNameWhenMappingExists() throws Exception {
        when(nameMappingService.findFullName("Kishaun")).thenReturn(Optional.of("Kishaunjith Senthiljith"));

        mockMvc.perform(get("/api/names/Kishaun"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.shortName").value("Kishaun"))
                .andExpect(jsonPath("$.fullName").value("Kishaunjith Senthiljith"));
    }

    @Test
    void searchReturnsNotFoundWhenNoMapping() throws Exception {
        when(nameMappingService.findFullName("Unknown")).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/names/Unknown"))
                .andExpect(status().isNotFound());
    }

    @Test
    void addReturnsCreatedWhenMappingIsNew() throws Exception {
        when(nameMappingService.addMapping(eq("Navei"), eq("Naveijith Indrajith")))
                .thenReturn(new NameMapping("Navei", "Naveijith Indrajith"));

        mockMvc.perform(post("/api/names")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"shortName\":\"Navei\",\"fullName\":\"Naveijith Indrajith\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.shortName").value("Navei"))
                .andExpect(jsonPath("$.fullName").value("Naveijith Indrajith"));
    }

    @Test
    void addReturnsBadRequestWhenFieldsAreBlank() throws Exception {
        mockMvc.perform(post("/api/names")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"shortName\":\"\",\"fullName\":\"Someone\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void addReturnsConflictWhenShortNameAlreadyExists() throws Exception {
        when(nameMappingService.addMapping(any(), any())).thenThrow(new DuplicateNameException("Kishaun"));

        mockMvc.perform(post("/api/names")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"shortName\":\"Kishaun\",\"fullName\":\"Someone Else\"}"))
                .andExpect(status().isConflict());
    }

    @Test
    void listAllReturnsAllMappings() throws Exception {
        when(nameMappingService.findAll()).thenReturn(List.of(
                new NameMapping("Kishaun", "Kishaunjith Senthiljith"),
                new NameMapping("Navei", "Naveijith Indrajith")));

        mockMvc.perform(get("/api/names"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].shortName").value("Kishaun"))
                .andExpect(jsonPath("$[1].shortName").value("Navei"));
    }

    @Test
    void deleteReturnsNoContentWhenMappingExisted() throws Exception {
        when(nameMappingService.deleteByShortName("Kishaun")).thenReturn(true);

        mockMvc.perform(delete("/api/names/Kishaun"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteReturnsNotFoundWhenMappingDidNotExist() throws Exception {
        when(nameMappingService.deleteByShortName("Unknown")).thenReturn(false);

        mockMvc.perform(delete("/api/names/Unknown"))
                .andExpect(status().isNotFound());
    }
}
