package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.PetTypeDTO;
import com.tecsup.petclinic.exceptions.PetTypeNotFoundException;
import java.util.List;

public interface PetTypeService {
    PetTypeDTO create(PetTypeDTO typesDTO);
    PetTypeDTO findById(Integer id) throws PetTypeNotFoundException;
    List<PetTypeDTO> findAll();
    PetTypeDTO update(PetTypeDTO typesDTO) throws PetTypeNotFoundException;
    void delete(Integer id) throws PetTypeNotFoundException;
}
// Debes actualizar PetTypeServiceImpl para implementar esta interfaz