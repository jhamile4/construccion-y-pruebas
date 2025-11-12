package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.VetDTO;
import com.tecsup.petclinic.entities.Vet;
import com.tecsup.petclinic.exceptions.VetNotFoundException;
import com.tecsup.petclinic.mapper.VetMapper;
import com.tecsup.petclinic.repositories.VetRepository;
import com.tecsup.petclinic.services.VetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VetServiceImpl implements VetService {

    @Autowired
    private VetRepository vetRepository;
    
    @Autowired
    private VetMapper mapper;

    @Override
    public VetDTO create(VetDTO vetDTO) {
        Vet vet = mapper.mapToEntity(vetDTO);
        Vet newVet = vetRepository.save(vet);
        return mapper.mapToDto(newVet);
    }
    
    @Override
    public VetDTO findById(Integer id) throws VetNotFoundException {
        Vet vet = vetRepository.findById(id)
                               .orElseThrow(() -> new VetNotFoundException("Vet not found with id: " + id));
        return mapper.mapToDto(vet);
    }

    @Override
    public List<VetDTO> findAll() {
        return mapper.mapToDtoList(vetRepository.findAll());
    }
    
    @Override
    public VetDTO update(VetDTO vetDTO) throws VetNotFoundException {
        Vet existingVet = vetRepository.findById(vetDTO.getId())
                                     .orElseThrow(() -> new VetNotFoundException("Vet not found with id: " + vetDTO.getId()));
        
        // Actualiza campos manualmente o usa MapStruct con ignore=true en ID
        existingVet.setFirstName(vetDTO.getFirstName());
        existingVet.setLastName(vetDTO.getLastName());
        
        // Las especialidades también deberían actualizarse si se incluyen en el DTO
        
        Vet updatedVet = vetRepository.save(existingVet);
        return mapper.mapToDto(updatedVet);
    }
    
    @Override
    public void delete(Integer id) throws VetNotFoundException {
        Vet vetToDelete = vetRepository.findById(id)
                                      .orElseThrow(() -> new VetNotFoundException("Vet not found with id: " + id));
        vetRepository.delete(vetToDelete);
    }
}