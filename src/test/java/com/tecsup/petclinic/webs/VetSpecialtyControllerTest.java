package com.tecsup.petclinic.webs; 

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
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
public class VetSpecialtyControllerTest {

    // Asumimos un endpoint para gestionar las asignaciones de especialidades a veterinarios
    private static final String API_VET_SPECIALTIES = "/api/vet_specialties";

    @Autowired
    private MockMvc mockMvc;

    // Asume que Vet ID 1 y Specialty ID 1 existen en la BD de prueba
    private static final String ASSIGNMENT_JSON = 
        "{\"vetId\":1, \"specialtyId\":1}"; 
    
    // Asume un endpoint para obtener todas las asignaciones de un vet
    private static final String API_VET_SPECIALTIES_BY_VET = "/api/vet_specialties/vet/{vetId}";


    // --- 1. Prueba de Asignación (POST) ---
    @Test
    @DisplayName("Asignar especialidad a veterinario - POST /api/vet_specialties")
    public void testAssignSpecialtyToVet() throws Exception {
        ResultActions actions = mockMvc.perform(post(API_VET_SPECIALTIES)
                .content(ASSIGNMENT_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON));

        // Verifica la asignación exitosa (podría devolver 201 o 200)
        actions.andExpect(status().isCreated());
        // Puedes agregar más aserciones si la API devuelve el objeto asignado
    }

    // --- 2. Prueba de Búsqueda por Vet ID (GET) ---
    @Test
    @DisplayName("Buscar especialidades asignadas a un Vet - GET /api/vet_specialties/vet/{vetId}")
    public void testFindSpecialtiesByVetId() throws Exception {
        int VET_ID = 1; 

        // Aseguramos la asignación primero
        mockMvc.perform(post(API_VET_SPECIALTIES)
                .content(ASSIGNMENT_JSON)
                .contentType(MediaType.APPLICATION_JSON));
                
        ResultActions actions = mockMvc.perform(get(API_VET_SPECIALTIES_BY_VET, VET_ID)
                .accept(MediaType.APPLICATION_JSON));

        // Verifica que devuelve una lista de especialidades para el vet 1
        actions.andExpect(status().isOk())
               .andExpect(jsonPath("$").isArray())
               .andExpect(jsonPath("$[0].name").exists()); // Verifica que devuelve la especialidad
    }
}