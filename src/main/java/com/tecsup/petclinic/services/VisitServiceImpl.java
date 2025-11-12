package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.VisitDTO;
import com.tecsup.petclinic.entities.Visit;
import com.tecsup.petclinic.exceptions.VisitNotFoundException;
import com.tecsup.petclinic.mapper.VisitMapper;
import com.tecsup.petclinic.repositories.VisitRepository;
import com.tecsup.petclinic.services.VisitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VisitServiceImpl implements VisitService {

    @Autowired
    private VisitRepository visitRepository;
    
    @Autowired
    private VisitMapper mapper;

    @Override
    public VisitDTO create(VisitDTO visitDTO) {
        Visit visit = mapper.mapToEntity(visitDTO);
        Visit newVisit = visitRepository.save(visit);
        return mapper.mapToDto(newVisit);
    }
    
    @Override
    public VisitDTO findById(Integer id) throws VisitNotFoundException {
        Visit visit = visitRepository.findById(id)
                               .orElseThrow(() -> new VisitNotFoundException("Visit not found with id: " + id));
        return mapper.mapToDto(visit);
    }

    @Override
    public List<VisitDTO> findAll() {
        return mapper.mapToDtoList(visitRepository.findAll());
    }

    @Override
    public List<VisitDTO> findByPetId(Integer petId) {
        // Usa el método personalizado del repositorio
        return mapper.mapToDtoList(visitRepository.findByPetId(petId));
    }
    
    @Override
    public VisitDTO update(VisitDTO visitDTO) throws VisitNotFoundException {
        Visit existingVisit = visitRepository.findById(visitDTO.getId())
                                     .orElseThrow(() -> new VisitNotFoundException("Visit not found with id: " + visitDTO.getId()));
        
        existingVisit.setVisitDate(visitDTO.getVisitDate()); // Asume que la fecha es un String o se parsea
        existingVisit.setDescription(visitDTO.getDescription());
        // Se asume que petId no se actualiza o se maneja en el DTO
        
        Visit updatedVisit = visitRepository.save(existingVisit);
        return mapper.mapToDto(updatedVisit);
    }
    
    @Override
    public void delete(Integer id) throws VisitNotFoundException {
        Visit visitToDelete = visitRepository.findById(id)
                                      .orElseThrow(() -> new VisitNotFoundException("Visit not found with id: " + id));
        visitRepository.delete(visitToDelete);
    }
}