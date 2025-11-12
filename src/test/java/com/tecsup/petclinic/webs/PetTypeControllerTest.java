package com.tecsup.petclinic.webs; 

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class PetTypeControllerTest {

    private static final String API_TYPES = "/api/types";

    @Autowired
    private MockMvc mockMvc;

    private static final String NEW_TYPE_JSON = "{\"name\":\"Iguana\"}";
    private static final String UPDATE_TYPE_JSON = "{\"name\":\"Hamster Dorado\"}";


    // --- 1. Prueba de Creación (POST) ---
    @Test
    @DisplayName("Crear un nuevo tipo de mascota - POST /api/types")
    public void testCreateType() throws Exception {
        ResultActions actions = mockMvc.perform(post(API_TYPES)
                .content(NEW_TYPE_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON));

        actions.andExpect(status().isCreated())
               .andExpect(jsonPath("$.id").isNumber())
               .andExpect(jsonPath("$.name").value("Iguana"));
    }

    // --- 2. Prueba de Búsqueda General (GET) ---
    @Test
    @DisplayName("Buscar todos los tipos de mascota - GET /api/types")
    public void testFindAllTypes() throws Exception {
        ResultActions actions = mockMvc.perform(get(API_TYPES)
                .accept(MediaType.APPLICATION_JSON));

        actions.andExpect(status().isOk())
               .andExpect(jsonPath("$").isArray());
    }

    // --- 3. Prueba de Actualización (PUT) ---
    @Test
    @DisplayName("Actualizar un tipo de mascota existente - PUT /api/types/{id}")
    public void testUpdateType() throws Exception {
        // Asumiendo que el ID 1 existe
        int TYPE_ID_TO_UPDATE = 1; 

        ResultActions actions = mockMvc.perform(put(API_TYPES + "/{id}", TYPE_ID_TO_UPDATE)
                .content(UPDATE_TYPE_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON));

        actions.andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value(TYPE_ID_TO_UPDATE))
               .andExpect(jsonPath("$.name").value("Hamster Dorado"));
    }
}