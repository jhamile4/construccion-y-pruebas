package com.tecsup.petclinic.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString; // Asegúrate de importar ToString y EqualsAndHashCode
import lombok.EqualsAndHashCode;

import java.util.Set;

@NoArgsConstructor
@Entity(name = "vets")
@Data
public class Vet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "vet_specialties",
        joinColumns = @JoinColumn(name = "vet_id"),
        inverseJoinColumns = @JoinColumn(name = "specialty_id")
    )
    @ToString.Exclude // ⬅️ CORRECCIÓN CLAVE 1: Excluir de toString()
    @EqualsAndHashCode.Exclude // ⬅️ CORRECCIÓN CLAVE 2: Excluir de equals() y hashCode()
    private Set<Specialty> specialties;
}