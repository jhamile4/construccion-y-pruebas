package com.tecsup.petclinic.webs;

import com.tecsup.petclinic.dtos.PetTypeDTO;
import com.tecsup.petclinic.exceptions.PetTypeNotFoundException;
import com.tecsup.petclinic.services.PetTypeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/types") // El endpoint de la API se mantiene como /api/types
public class PetTypeController {

    private final PetTypeService petTypeService;

    public PetTypeController(PetTypeService petTypeService) {
        this.petTypeService = petTypeService;
    }

    @GetMapping
    public ResponseEntity<List<PetTypeDTO>> findAllTypes() {
        return ResponseEntity.ok(petTypeService.findAll());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<PetTypeDTO> create(@RequestBody PetTypeDTO petTypeDTO) {
        PetTypeDTO newType = petTypeService.create(petTypeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(newType);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PetTypeDTO> findById(@PathVariable Integer id) {
        try {
            PetTypeDTO petTypeDto = petTypeService.findById(id);
            return ResponseEntity.ok(petTypeDto);
        } catch (PetTypeNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PetTypeDTO> update(@RequestBody PetTypeDTO petTypeDTO, @PathVariable Integer id) {
        try {
            petTypeService.findById(id); // Verifica existencia
            petTypeDTO.setId(id);
            PetTypeDTO updatedType = petTypeService.update(petTypeDTO);
            return ResponseEntity.ok(updatedType);
        } catch (PetTypeNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        try {
            petTypeService.delete(id);
            return ResponseEntity.ok("Delete ID: " + id);
        } catch (PetTypeNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}