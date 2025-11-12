package com.tecsup.petclinic.webs;

import com.tecsup.petclinic.dtos.OwnerDTO;
import com.tecsup.petclinic.exceptions.OwnerNotFoundException;
import com.tecsup.petclinic.services.OwnerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/owners")
public class OwnerController {

    private static final Logger logger = LoggerFactory.getLogger(OwnerController.class);

    @Autowired
    private OwnerService ownerService;

    // =================================================================
    // 1. Obtener todos los Owners (GET /owners)
    // Devuelve una lista simple de OwnerDTOs.
    // =================================================================
    @GetMapping
    public ResponseEntity<List<OwnerDTO>> findAll() {
        // La capa de servicio (OwnerService) ya devuelve List<OwnerDTO>, 
        // por lo que no necesitamos un mapeo manual aquí.
        List<OwnerDTO> owners = ownerService.findAll();
        logger.info("Found all owners: {}", owners);
        return ResponseEntity.ok(owners);
    }

    // =================================================================
    // 2. Obtener Owner por ID (GET /owners/{id})
    // =================================================================
    @GetMapping(value = "/{ownerId}")
    public ResponseEntity<OwnerDTO> findById(@PathVariable Integer ownerId) {
        try {
            OwnerDTO ownerDTO = ownerService.findById(ownerId);
            return ResponseEntity.ok(ownerDTO);
        } catch (OwnerNotFoundException e) {
            logger.error("Owner not found with ID: {}", ownerId);
            return ResponseEntity.notFound().build();
        }
    }

    // =================================================================
    // 3. Crear un nuevo Owner (POST /owners)
    // =================================================================
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<OwnerDTO> create(@RequestBody OwnerDTO ownerDTO) {
        // El servicio se encarga de asignar el ID y guardar.
        OwnerDTO savedOwner = ownerService.create(ownerDTO);
        return new ResponseEntity<>(savedOwner, HttpStatus.CREATED);
    }

    // =================================================================
    // 4. Actualizar un Owner existente (PUT /owners/{id})
    // =================================================================
    @PutMapping(value = "/{ownerId}")
    public ResponseEntity<OwnerDTO> update(@RequestBody OwnerDTO ownerDTO, @PathVariable Integer ownerId) {
        try {
            // Asegurarse de que el DTO a actualizar tenga el ID del path
            ownerDTO.setId(ownerId); 
            OwnerDTO updatedOwner = ownerService.update(ownerDTO);
            return new ResponseEntity<>(updatedOwner, HttpStatus.OK);
            
        } catch (OwnerNotFoundException e) {
            logger.error("Owner not found for update with ID: {}", ownerId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // =================================================================
    // 5. Eliminar un Owner (DELETE /owners/{id})
    // =================================================================
    @DeleteMapping(value = "/{ownerId}")
    public ResponseEntity<Void> delete(@PathVariable Integer ownerId) {
        try {
            ownerService.delete(ownerId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204 No Content
        } catch (OwnerNotFoundException e) {
            logger.error("Owner not found for delete with ID: {}", ownerId);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404 Not Found
        }
    }
}