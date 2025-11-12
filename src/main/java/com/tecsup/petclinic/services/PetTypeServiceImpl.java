package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.PetTypeDTO;
import com.tecsup.petclinic.entities.PetType;
import com.tecsup.petclinic.exceptions.PetTypeNotFoundException;
import com.tecsup.petclinic.mapper.PetTypeMapper;
import com.tecsup.petclinic.repositories.PetTypeRepository;
import com.tecsup.petclinic.services.PetTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetTypeServiceImpl implements PetTypeService { // ¡PetTypeService!

    @Autowired
    private PetTypeRepository petTypeRepository; // ¡PetTypeRepository!
    
    @Autowired
    private PetTypeMapper mapper; // ¡PetTypeMapper!

    @Override
    public PetTypeDTO create(PetTypeDTO typesDTO) {
        PetType type = mapper.mapToEntity(typesDTO);
        PetType newType = petTypeRepository.save(type);
        return mapper.mapToDto(newType);
    }
    
    @Override
    public PetTypeDTO findById(Integer id) throws PetTypeNotFoundException {
        PetType type = petTypeRepository.findById(id)
                               .orElseThrow(() -> new PetTypeNotFoundException("PetType not found with id: " + id));
        return mapper.mapToDto(type);
    }

    @Override
    public List<PetTypeDTO> findAll() {
        return mapper.mapToDtoList(petTypeRepository.findAll());
    }
    
    @Override
    public PetTypeDTO update(PetTypeDTO typesDTO) throws PetTypeNotFoundException {
        PetType existingType = petTypeRepository.findById(typesDTO.getId())
                                     .orElseThrow(() -> new PetTypeNotFoundException("PetType not found with id: " + typesDTO.getId()));
        
        existingType.setName(typesDTO.getName());
        
        PetType updatedType = petTypeRepository.save(existingType);
        return mapper.mapToDto(updatedType);
    }
    
    @Override
    public void delete(Integer id) throws PetTypeNotFoundException {
        PetType typeToDelete = petTypeRepository.findById(id)
                                      .orElseThrow(() -> new PetTypeNotFoundException("PetType not found with id: " + id));
        petTypeRepository.delete(typeToDelete);
    }
}