package com.tecsup.petclinic.mapper;

import com.tecsup.petclinic.dtos.VisitDTO;
import com.tecsup.petclinic.entities.Visit;
import com.tecsup.petclinic.entities.Pet;
import org.mapstruct.Mapper;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface VisitMapper {

    // MapStruct-generated implementation could be used, but we provide
    // explicit default methods to handle petId <-> Pet mapping.
    default VisitDTO mapToDto(Visit visit) {
        if (visit == null) return null;
        VisitDTO dto = new VisitDTO();
        dto.setId(visit.getId() != null ? visit.getId().intValue() : null);
        dto.setVisitDate(visit.getVisitDate());
        dto.setDescription(visit.getDescription());
        if (visit.getPet() != null) {
            dto.setPetId(visit.getPet().getId());
        }
        return dto;
    }

    default Visit mapToEntity(VisitDTO visitDTO) {
        if (visitDTO == null) return null;
        Visit visit = new Visit();
        // id is generated; if DTO has id, set it (types differ: Visit.id is Long)
        if (visitDTO.getId() != null) {
            visit.setId(visitDTO.getId().longValue());
        }
        visit.setVisitDate(visitDTO.getVisitDate());
        visit.setDescription(visitDTO.getDescription());
        if (visitDTO.getPetId() != null) {
            Pet pet = new Pet();
            pet.setId(visitDTO.getPetId());
            visit.setPet(pet);
        }
        return visit;
    }

    default List<VisitDTO> mapToDtoList(List<Visit> visits) {
        if (visits == null) return null;
        return visits.stream().map(this::mapToDto).collect(Collectors.toList());
    }

}