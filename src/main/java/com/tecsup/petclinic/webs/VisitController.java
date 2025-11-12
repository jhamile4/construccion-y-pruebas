package com.tecsup.petclinic.webs;

import com.tecsup.petclinic.dtos.VisitDTO;
import com.tecsup.petclinic.exceptions.VisitNotFoundException;
import com.tecsup.petclinic.services.VisitService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/visits")
public class VisitController {

    private final VisitService visitService;

    public VisitController(VisitService visitService) {
        this.visitService = visitService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<VisitDTO> create(@RequestBody VisitDTO visitDTO) {
        VisitDTO newVisit = visitService.create(visitDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(newVisit);
    }
    
    // Endpoint utilizado en la prueba: /api/visits/pets/{petId}
    @GetMapping("/pets/{petId}")
    public ResponseEntity<List<VisitDTO>> findByPetId(@PathVariable Integer petId) {
        List<VisitDTO> visits = visitService.findByPetId(petId);
        return ResponseEntity.ok(visits);
    }
    
    // ... Implementa GET/{id}, PUT y DELETE ...
}