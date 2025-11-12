package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.OwnerDTO;
import com.tecsup.petclinic.entities.Owner;
import com.tecsup.petclinic.exceptions.OwnerNotFoundException;
import com.tecsup.petclinic.mapper.OwnerMapper;
import com.tecsup.petclinic.repositories.OwnerRepository;
import com.tecsup.petclinic.services.OwnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OwnerServiceImpl implements OwnerService {

    @Autowired
    private OwnerRepository ownerRepository;
    
    @Autowired
    private OwnerMapper mapper;

    @Override
    public OwnerDTO create(OwnerDTO ownerDTO) {
        Owner owner = mapper.mapToEntity(ownerDTO);
        Owner newOwner = ownerRepository.save(owner);
        return mapper.mapToDto(newOwner);
    }
    
    @Override
    public OwnerDTO findById(Integer id) throws OwnerNotFoundException {
        Owner owner = ownerRepository.findById(id)
                               .orElseThrow(() -> new OwnerNotFoundException("Owner not found with id: " + id));
        return mapper.mapToDto(owner);
    }

    @Override
    public List<OwnerDTO> findAll() {
        return mapper.mapToDtoList(ownerRepository.findAll());
    }
    
    @Override
    public OwnerDTO update(OwnerDTO ownerDTO) throws OwnerNotFoundException {
        // Lógica similar a VetServiceImpl.update, asegurando que existe y guardando los cambios.
        Owner existingOwner = ownerRepository.findById(ownerDTO.getId())
                                     .orElseThrow(() -> new OwnerNotFoundException("Owner not found with id: " + ownerDTO.getId()));
        
        existingOwner.setFirstName(ownerDTO.getFirstName());
        existingOwner.setLastName(ownerDTO.getLastName());
        existingOwner.setAddress(ownerDTO.getAddress());
        existingOwner.setCity(ownerDTO.getCity());
        existingOwner.setTelephone(ownerDTO.getTelephone());
        
        Owner updatedOwner = ownerRepository.save(existingOwner);
        return mapper.mapToDto(updatedOwner);
    }
    
    @Override
    public void delete(Integer id) throws OwnerNotFoundException {
        Owner ownerToDelete = ownerRepository.findById(id)
                                      .orElseThrow(() -> new OwnerNotFoundException("Owner not found with id: " + id));
        ownerRepository.delete(ownerToDelete);
    }
}