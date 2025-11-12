package com.tecsup.petclinic.mapper;

import com.tecsup.petclinic.dtos.PetTypeDTO;
import com.tecsup.petclinic.entities.PetType; // ¡Entidad corregida!
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface PetTypeMapper {
    PetTypeDTO mapToDto(PetType type);
    PetType mapToEntity(PetTypeDTO typesDTO);
    List<PetTypeDTO> mapToDtoList(List<PetType> types);
}