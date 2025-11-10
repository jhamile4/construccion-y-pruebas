package com.tecsup.petclinic.webs; 

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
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
public class VisitControllerTest {

    private static final String API_VISITS = "/api/visits";

    @Autowired
    private MockMvc mockMvc;

    // Nota: El petId debe existir en la base de datos de prueba (data.sql)
    private static final String NEW_VISIT_JSON = 
        "{\"date\":\"2025/12/25\",\"description\":\"Vacuna anual\",\"petId\":1}"; 
    private static final String UPDATE_VISIT_JSON = 
        "{\"date\":\"2025/12/25\",\"description\":\"Chequeo de rutina\",\"petId\":1}";

    // --- 1. Prueba de Creación (POST) ---
    @Test
    @DisplayName("Crear una nueva visita - POST /api/visits")
    public void testCreateVisit() throws Exception {
        ResultActions actions = mockMvc.perform(post(API_VISITS)
                .content(NEW_VISIT_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON));

        actions.andExpect(status().isCreated())
               .andExpect(jsonPath("$.id").isNumber())
               .andExpect(jsonPath("$.description").value("Vacuna anual"))
               .andExpect(jsonPath("$.petId").value(1));
    }

    // --- 2. Prueba de Búsqueda por Pet ID (GET) ---
    // El controlador de visitas a menudo tiene un endpoint para buscar por Pet ID
    @Test
    @DisplayName("Buscar visitas por Pet ID - GET /api/visits/pets/{petId}")
    public void testFindVisitsByPetId() throws Exception {
        int PET_ID = 1; 

        // Crea una visita primero para asegurar que haya datos.
        mockMvc.perform(post(API_VISITS)
                .content(NEW_VISIT_JSON)
                .contentType(MediaType.APPLICATION_JSON));
                
        ResultActions actions = mockMvc.perform(get(API_VISITS + "/pets/{petId}", PET_ID)
                .accept(MediaType.APPLICATION_JSON));

        actions.andExpect(status().isOk())
               .andExpect(jsonPath("$").isArray())
               .andExpect(jsonPath("$[0].petId").value(PET_ID));
    }
}