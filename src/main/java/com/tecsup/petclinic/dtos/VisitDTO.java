package com.tecsup.petclinic.dtos;

import java.time.LocalDate;

import lombok.Data;

@Data
public class VisitDTO {
    private Integer id;
    private LocalDate visitDate; // Generalmente se usa String o LocalDate
    private String description;
    private Integer petId;
}