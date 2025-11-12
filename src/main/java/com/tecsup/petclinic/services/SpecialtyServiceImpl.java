package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.SpecialtyDTO;
import com.tecsup.petclinic.entities.Specialty;
import com.tecsup.petclinic.exceptions.SpecialtyNotFoundException;
import com.tecsup.petclinic.mapper.SpecialtyMapper;
import com.tecsup.petclinic.repositories.SpecialtyRepository;
import com.tecsup.petclinic.services.SpecialtyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpecialtyServiceImpl implements SpecialtyService {

    @Autowired
    private SpecialtyRepository specialtyRepository;
    
    @Autowired
    private SpecialtyMapper mapper;

    @Override
    public SpecialtyDTO create(SpecialtyDTO specialtyDTO) {
        Specialty specialty = mapper.mapToEntity(specialtyDTO);
        Specialty newSpecialty = specialtyRepository.save(specialty);
        return mapper.mapToDto(newSpecialty);
    }
    
    @Override
    public SpecialtyDTO findById(Integer id) throws SpecialtyNotFoundException {
        Specialty specialty = specialtyRepository.findById(id)
                               .orElseThrow(() -> new SpecialtyNotFoundException("Specialty not found with id: " + id));
        return mapper.mapToDto(specialty);
    }

    @Override
    public List<SpecialtyDTO> findAll() {
        return mapper.mapToDtoList(specialtyRepository.findAll());
    }
    
    @Override
    public SpecialtyDTO update(SpecialtyDTO specialtyDTO) throws SpecialtyNotFoundException {
        Specialty existingSpecialty = specialtyRepository.findById(specialtyDTO.getId())
                                     .orElseThrow(() -> new SpecialtyNotFoundException("Specialty not found with id: " + specialtyDTO.getId()));
        
        existingSpecialty.setName(specialtyDTO.getName());
        
        Specialty updatedSpecialty = specialtyRepository.save(existingSpecialty);
        return mapper.mapToDto(updatedSpecialty);
    }
    
    @Override
    public void delete(Integer id) throws SpecialtyNotFoundException {
        Specialty specialtyToDelete = specialtyRepository.findById(id)
                                      .orElseThrow(() -> new SpecialtyNotFoundException("Specialty not found with id: " + id));
        specialtyRepository.delete(specialtyToDelete);
    }
}