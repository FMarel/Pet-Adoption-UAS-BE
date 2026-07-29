package com.pet.petapi.repository;

import com.pet.petapi.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PetRepository extends JpaRepository<Pet, Integer> {

}