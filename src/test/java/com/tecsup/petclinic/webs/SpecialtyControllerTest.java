package com.tecsup.petclinic.webs; 

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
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
public class SpecialtyControllerTest {

    private static final String API_SPECIALTIES = "/api/specialties";

    @Autowired
    private MockMvc mockMvc;

    private static final String NEW_SPECIALTY_JSON = "{\"name\":\"Cirugia Menor\"}";
    private static final String UPDATE_SPECIALTY_JSON = "{\"name\":\"Odontologia Actualizada\"}";


    // --- 1. Prueba de Creación (POST) ---
    @Test
    @DisplayName("Crear una nueva especialidad - POST /api/specialties")
    public void testCreateSpecialty() throws Exception {
        ResultActions actions = mockMvc.perform(post(API_SPECIALTIES)
                .content(NEW_SPECIALTY_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON));

        actions.andExpect(status().isCreated())
               .andExpect(jsonPath("$.id").isNumber())
               .andExpect(jsonPath("$.name").value("Cirugia Menor"));
    }

    // --- 2. Prueba de Búsqueda General (GET) ---
    @Test
    @DisplayName("Buscar todas las especialidades - GET /api/specialties")
    public void testFindAllSpecialties() throws Exception {
        ResultActions actions = mockMvc.perform(get(API_SPECIALTIES)
                .accept(MediaType.APPLICATION_JSON));

        actions.andExpect(status().isOk())
               .andExpect(jsonPath("$").isArray());
    }

    // --- 3. Prueba de Búsqueda por ID (GET) ---
    @Test
    @DisplayName("Buscar especialidad por ID existente - GET /api/specialties/{id}")
    public void testFindSpecialtyByIdSuccess() throws Exception {
        // Asumiendo que el ID 1 existe en la base de datos de prueba
        int SPECIALTY_ID = 1; 

        ResultActions actions = mockMvc.perform(get(API_SPECIALTIES + "/{id}", SPECIALTY_ID)
                .accept(MediaType.APPLICATION_JSON));

        actions.andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value(SPECIALTY_ID))
               .andExpect(jsonPath("$.name").exists());
    }

    // --- 4. Prueba de Actualización (PUT) ---
    @Test
    @DisplayName("Actualizar una especialidad existente - PUT /api/specialties/{id}")
    public void testUpdateSpecialty() throws Exception {
        // Asumiendo que el ID 1 existe
        int SPECIALTY_ID_TO_UPDATE = 1; 

        ResultActions actions = mockMvc.perform(put(API_SPECIALTIES + "/{id}", SPECIALTY_ID_TO_UPDATE)
                .content(UPDATE_SPECIALTY_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON));

        actions.andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value(SPECIALTY_ID_TO_UPDATE))
               .andExpect(jsonPath("$.name").value("Odontologia Actualizada"));
    }
}