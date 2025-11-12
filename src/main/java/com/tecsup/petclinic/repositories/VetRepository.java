package com.tecsup.petclinic.repositories;

import com.tecsup.petclinic.entities.Vet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VetRepository extends JpaRepository<Vet, Integer> {
    // Aquí puedes añadir métodos de búsqueda personalizados si los usaste en el servicio
    List<Vet> findByLastName(String lastName);
}