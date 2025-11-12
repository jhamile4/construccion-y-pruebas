package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.SpecialtyDTO;
import com.tecsup.petclinic.exceptions.SpecialtyNotFoundException;
import java.util.List;

public interface SpecialtyService {
    SpecialtyDTO create(SpecialtyDTO specialtyDTO);
    SpecialtyDTO findById(Integer id) throws SpecialtyNotFoundException;
    List<SpecialtyDTO> findAll();
    SpecialtyDTO update(SpecialtyDTO specialtyDTO) throws SpecialtyNotFoundException;
    void delete(Integer id) throws SpecialtyNotFoundException;
}