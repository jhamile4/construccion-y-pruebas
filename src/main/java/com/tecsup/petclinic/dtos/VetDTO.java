package com.tecsup.petclinic.dtos;

import lombok.Data;
import java.util.Set;

@Data
public class VetDTO {
    private Integer id;
    private String firstName;
    private String lastName;
    // Asumiendo que también existe SpecialtyDTO
    private Set<SpecialtyDTO> specialties; 
}