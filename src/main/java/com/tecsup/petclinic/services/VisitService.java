package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.VisitDTO;
import com.tecsup.petclinic.exceptions.VisitNotFoundException;
import java.util.List;

public interface VisitService {
    VisitDTO create(VisitDTO visitDTO);
    VisitDTO findById(Integer id) throws VisitNotFoundException;
    List<VisitDTO> findAll();
    List<VisitDTO> findByPetId(Integer petId);
    VisitDTO update(VisitDTO visitDTO) throws VisitNotFoundException;
    void delete(Integer id) throws VisitNotFoundException;
}