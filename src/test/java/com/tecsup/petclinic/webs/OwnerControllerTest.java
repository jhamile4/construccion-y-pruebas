package com.tecsup.petclinic.webs; // Asegúrate de que este es el paquete correcto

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
 * Pruebas de Integración para el controlador OwnerController.
 * Asegúrate de tener implementados OwnerController, OwnerService, OwnerDTO y OwnerMapper.
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class OwnerControllerTest {

    private static final String API_OWNERS = "/api/owners";

    @Autowired
    private MockMvc mockMvc;

    // --- JSON de ejemplo para la entidad Owner ---
    private static final String NEW_OWNER_JSON = 
        "{\"firstName\":\"Maria\",\"lastName\":\"Perez\",\"address\":\"Av. Lima 123\",\"city\":\"Lima\",\"telephone\":\"987654321\"}";
        
    private static final String UPDATE_OWNER_JSON = 
        "{\"firstName\":\"Maria\",\"lastName\":\"Perez_Updated\",\"address\":\"Av. Lima 123\",\"city\":\"Lima\",\"telephone\":\"987654321\"}";


    // --- 1. Prueba de Creación (POST) ---
    @Test
    @DisplayName("Crear un nuevo dueño - POST /api/owners")
    public void testCreateOwner() throws Exception {
        ResultActions actions = mockMvc.perform(post(API_OWNERS)
                .content(NEW_OWNER_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON));

        // Verifica el estado HTTP (201 Created) y los datos clave
        actions.andExpect(status().isCreated())
               .andExpect(jsonPath("$.id").isNumber())
               .andExpect(jsonPath("$.firstName").value("Maria"))
               .andExpect(jsonPath("$.lastName").value("Perez"));
    }

    // --- 2. Prueba de Búsqueda General (GET) ---
    @Test
    @DisplayName("Buscar todos los dueños - GET /api/owners")
    public void testFindAllOwners() throws Exception {
        ResultActions actions = mockMvc.perform(get(API_OWNERS)
                .accept(MediaType.APPLICATION_JSON));

        // Verifica el estado HTTP (200 OK) y el tipo de respuesta
        actions.andExpect(status().isOk())
               .andExpect(jsonPath("$").isArray());
    }

    // --- 3. Prueba de Búsqueda por ID (GET) ---
    @Test
    @DisplayName("Buscar dueño por ID existente - GET /api/owners/{id}")
    public void testFindOwnerByIdSuccess() throws Exception {
        // Asumiendo que el ID 1 existe en la base de datos de prueba
        int OWNER_ID = 1; 

        ResultActions actions = mockMvc.perform(get(API_OWNERS + "/{id}", OWNER_ID)
                .accept(MediaType.APPLICATION_JSON));

        // Verifica éxito y datos del dueño
        actions.andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value(OWNER_ID))
               .andExpect(jsonPath("$.city").exists());
    }

    @Test
    @DisplayName("Buscar dueño por ID inexistente - GET /api/owners/{id}")
    public void testFindOwnerByIdNotFound() throws Exception {
        int NON_EXISTENT_ID = 999; 

        ResultActions actions = mockMvc.perform(get(API_OWNERS + "/{id}", NON_EXISTENT_ID)
                .accept(MediaType.APPLICATION_JSON));

        actions.andExpect(status().isNotFound());
    }

    // --- 4. Prueba de Actualización (PUT) ---
    @Test
    @DisplayName("Actualizar un dueño existente - PUT /api/owners/{id}")
    public void testUpdateOwner() throws Exception {
        // Asumiendo que el ID 1 existe en la base de datos de prueba
        int OWNER_ID_TO_UPDATE = 1; 

        ResultActions actions = mockMvc.perform(put(API_OWNERS + "/{id}", OWNER_ID_TO_UPDATE)
                .content(UPDATE_OWNER_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON));

        // Verifica el estado HTTP (200 OK) y que el apellido se haya actualizado
        actions.andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value(OWNER_ID_TO_UPDATE))
               .andExpect(jsonPath("$.lastName").value("Perez_Updated"));
    }
    
    // --- 5. Prueba de Eliminación (DELETE) ---
    @Test
    @DisplayName("Eliminar un dueño existente - DELETE /api/owners/{id}")
    public void testDeleteOwner() throws Exception {
        // Para simplificar, asumimos que el ID 6 existe y es seguro eliminarlo.
        // En una prueba ideal, primero se crea el recurso y luego se elimina.
        int OWNER_ID_TO_DELETE = 6; 
        
        // 1. Ejecutar la petición DELETE
        ResultActions deleteActions = mockMvc.perform(delete(API_OWNERS + "/{id}", OWNER_ID_TO_DELETE)
                .accept(MediaType.APPLICATION_JSON));

        // Verificar el estado HTTP
        deleteActions.andExpect(status().isOk());

        // 2. Verificar que el dueño ya no existe (Not Found)
        mockMvc.perform(get(API_OWNERS + "/{id}", OWNER_ID_TO_DELETE)
                .accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isNotFound());
    }
}