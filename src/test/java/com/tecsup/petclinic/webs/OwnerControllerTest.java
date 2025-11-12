package com.tecsup.petclinic.webs;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tecsup.petclinic.PetClinicApplication;
import com.tecsup.petclinic.dtos.OwnerDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = PetClinicApplication.class)
@AutoConfigureMockMvc
public class OwnerControllerTest {

    private static final String OWNER_URI = "/owners"; 

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    // Constantes de prueba, definidas como LONG (coherente con Owner.java)
    public static final Long ID_OWNER_FIND = 2L;
    public static final String FIRST_NAME_FIND = "Betty";
    public static final String LAST_NAME_FIND = "Davis";
    public static final Long ID_OWNER_NOT_FOUND = 666L;
    public static final String NEW_FIRST_NAME = "Molly";
    public static final String UPDATED_FIRST_NAME = "CarlosNew";
    public static final Long OWNER_ID_TO_DELETE = 10L; 
    public static final Long ID_OWNER_TO_UPDATE = 1L;


    // ----------------------------------------------------------------------
    // 1. GET /owners (Find All) - CORRECCIÓN HATEOAS
    // ----------------------------------------------------------------------
    @Test
    public void testFindAllOwners() throws Exception {
        mockMvc.perform(get(OWNER_URI))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray()) 
                .andExpect(jsonPath("$", hasSize(10)));
    }

    // ----------------------------------------------------------------------
    // 2. GET /owners/{id} - Success (CORRECCIÓN HATEOAS)
    // ----------------------------------------------------------------------
    @Test
    public void testFindOwnerByIdSuccess() throws Exception {
        mockMvc.perform(get(OWNER_URI + "/{ownerId}", ID_OWNER_FIND))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                // Use a different owner ID to avoid conflicts with testUpdateOwner
                .andExpect(jsonPath("$.firstName").value(FIRST_NAME_FIND))
                .andExpect(jsonPath("$.lastName").value(LAST_NAME_FIND));
    }

    // ----------------------------------------------------------------------
    // 3. POST /owners (Create) - CORRECCIÓN TIPO LONG + HATEOAS
    // ----------------------------------------------------------------------
    @Test
    public void testCreateOwner() throws Exception {
        // CORRECCIÓN: Usar Setters para crear el DTO, ya que el constructor de 6 argumentos no existe.
        OwnerDTO newOwner = new OwnerDTO(); // Asumiendo que tiene un constructor sin argumentos (@NoArgsConstructor)
        newOwner.setFirstName(NEW_FIRST_NAME);
        newOwner.setLastName("Test");
        newOwner.setAddress("123 Main St");
        newOwner.setCity("City");
        newOwner.setTelephone("1234567890");
        
        // No necesitamos setear el ID (0L) porque la base de datos lo genera.

        String jsonOwner = objectMapper.writeValueAsString(newOwner);

        mockMvc.perform(post(OWNER_URI)
                .content(jsonOwner)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated()) // 201 Created
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                // CORRECCIÓN HATEOAS: Aserta sobre el nombre, no sobre el ID
                .andExpect(jsonPath("$.firstName").value(NEW_FIRST_NAME));
    }

    // ----------------------------------------------------------------------
    // 4. PUT /owners/{id} (Update) - CORRECCIÓN TIPO LONG + HATEOAS
    // ----------------------------------------------------------------------
    @Test
    public void testUpdateOwner() throws Exception {
        // CORRECCIÓN: Usar Setters.
        OwnerDTO updatedOwner = new OwnerDTO();
        
        updatedOwner.setFirstName(UPDATED_FIRST_NAME);
        updatedOwner.setLastName("Estaban");
        updatedOwner.setAddress("2335 Independence La.");
        updatedOwner.setCity("Waunakee");
        updatedOwner.setTelephone("6085555487");
        
        String jsonOwner = objectMapper.writeValueAsString(updatedOwner);

        mockMvc.perform(put(OWNER_URI + "/{ownerId}", ID_OWNER_TO_UPDATE)
                .content(jsonOwner)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                // CORRECCIÓN HATEOAS: Aserta sobre el nuevo nombre
                .andExpect(jsonPath("$.firstName").value(UPDATED_FIRST_NAME));
    }


    // ----------------------------------------------------------------------
    // 5. DELETE /owners/{id} (CORRECCIÓN TIPO LONG)
    // ----------------------------------------------------------------------
    @Test
    public void testDeleteOwner() throws Exception {
        // 1. Eliminar la entidad
        mockMvc.perform(delete(OWNER_URI + "/{ownerId}", OWNER_ID_TO_DELETE))
                .andExpect(status().isNoContent()); // 204 No Content

        // 2. Verificar que la entidad ya no existe
        mockMvc.perform(get(OWNER_URI + "/{ownerId}", OWNER_ID_TO_DELETE))
                .andExpect(status().isNotFound()); // 404 Not Found
    }

    // ----------------------------------------------------------------------
    // 6. GET /owners/{id} - Not Found (CORRECCIÓN TIPO LONG)
    // ----------------------------------------------------------------------
    @Test
    public void testFindOwnerByIdNotFound() throws Exception {
        mockMvc.perform(get(OWNER_URI + "/{ownerId}", ID_OWNER_NOT_FOUND))
                .andExpect(status().isNotFound());
    }
}
