package com.tecsup.petclinic.webs; // Asegúrate de que este sea el paquete de tus controladores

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

/**
 * Pruebas de Integración para el controlador VetController.
 *
 * Utiliza @SpringBootTest para cargar el contexto completo.
 * Usa MockMvc para simular peticiones HTTP sin necesidad de un servidor real.
 * @Transactional asegura que las modificaciones a la BD se reviertan después de cada prueba.
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class VetControllerTest {

    private static final String API_VETS = "/api/vets";

    @Autowired
    private MockMvc mockMvc;

    // Constante para el contenido JSON de un nuevo Vet
    private static final String NEW_VET_JSON = "{\"firstName\":\"Javier\",\"lastName\":\"Farfan\",\"specialties\":[]}";
    
    // Constante para el contenido JSON de un Vet a actualizar (solo nombre)
    private static final String UPDATE_VET_JSON = "{\"firstName\":\"Javier_Updated\",\"lastName\":\"Farfan\",\"specialties\":[]}";


    // --- 1. Prueba de Creación (POST) ---
    @Test
    @DisplayName("Crear un nuevo veterinario - POST /api/vets")
    public void testCreateVet() throws Exception {
        ResultActions actions = mockMvc.perform(post(API_VETS)
                .content(NEW_VET_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON));

        // Verifica el estado HTTP (201 Created) y los datos creados
        actions.andExpect(status().isCreated())
               .andExpect(jsonPath("$.id").isNumber())
               .andExpect(jsonPath("$.firstName").value("Javier"))
               .andExpect(jsonPath("$.lastName").value("Farfan"));
    }

    // --- 2. Prueba de Búsqueda General (GET) ---
    @Test
    @DisplayName("Buscar todos los veterinarios - GET /api/vets")
    public void testFindAllVets() throws Exception {
        // Ejecutar la petición GET
        ResultActions actions = mockMvc.perform(get(API_VETS)
                .accept(MediaType.APPLICATION_JSON));

        // Verificar el estado HTTP (200 OK) y el contenido (debe devolver un array)
        actions.andExpect(status().isOk())
               .andExpect(jsonPath("$").isArray());
               // Si la base de datos de prueba tiene datos, podrías verificar el primer elemento:
               // .andExpect(jsonPath("$[0].firstName").exists());
    }

    // --- 3. Prueba de Búsqueda por ID (GET) ---
    // Nota: El ID 1 generalmente existe en la base de datos de prueba (data.sql)
    @Test
    @DisplayName("Buscar veterinario por ID existente - GET /api/vets/{id}")
    public void testFindVetByIdSuccess() throws Exception {
        int VET_ID = 1; 

        ResultActions actions = mockMvc.perform(get(API_VETS + "/{id}", VET_ID)
                .accept(MediaType.APPLICATION_JSON));

        // Verifica que el estado sea OK y que el objeto devuelto tenga el ID correcto
        actions.andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value(VET_ID))
               .andExpect(jsonPath("$.firstName").exists());
    }

    @Test
    @DisplayName("Buscar veterinario por ID inexistente - GET /api/vets/{id}")
    public void testFindVetByIdNotFound() throws Exception {
        int NON_EXISTENT_ID = 999; 

        ResultActions actions = mockMvc.perform(get(API_VETS + "/{id}", NON_EXISTENT_ID)
                .accept(MediaType.APPLICATION_JSON));

        // Verifica que el estado sea 404 Not Found (asumiendo que el controlador lo maneja)
        actions.andExpect(status().isNotFound());
    }

    // --- 4. Prueba de Actualización (PUT) ---
    @Test
    @DisplayName("Actualizar un veterinario existente - PUT /api/vets/{id}")
    public void testUpdateVet() throws Exception {
        int VET_ID_TO_UPDATE = 1; 

        ResultActions actions = mockMvc.perform(put(API_VETS + "/{id}", VET_ID_TO_UPDATE)
                .content(UPDATE_VET_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON));

        // Verifica el estado HTTP (200 OK) y el campo actualizado
        actions.andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value(VET_ID_TO_UPDATE))
               .andExpect(jsonPath("$.firstName").value("Javier_Updated"));
    }
    
    // --- 5. Prueba de Eliminación (DELETE) ---
    @Test
    @DisplayName("Eliminar un veterinario existente - DELETE /api/vets/{id}")
    public void testDeleteVet() throws Exception {
        // Primero, creamos un nuevo Vet para asegurar que podemos eliminarlo sin afectar datos de prueba fijos
        ResultActions createActions = mockMvc.perform(post(API_VETS)
            .content(NEW_VET_JSON)
            .accept(MediaType.APPLICATION_JSON)
            .contentType(MediaType.APPLICATION_JSON));

        // Extraer el ID del Vet recién creado
        String vetId = createActions.andReturn().getResponse().getContentAsString();
        Integer newVetId = new com.fasterxml.jackson.databind.ObjectMapper().readTree(vetId).get("id").asInt();

        // Ejecutar la petición DELETE
        ResultActions deleteActions = mockMvc.perform(delete(API_VETS + "/{id}", newVetId)
                .accept(MediaType.APPLICATION_JSON));

        // Verificar el estado HTTP (200 OK o 204 No Content, dependiendo de la implementación del controlador)
        deleteActions.andExpect(status().isOk());

        // Opcional: Verificar que el Vet ya no existe (Not Found)
        mockMvc.perform(get(API_VETS + "/{id}", newVetId)
                .accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isNotFound());
    }
}