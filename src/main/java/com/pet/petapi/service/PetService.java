package com.pet.petapi.service;

import com.pet.petapi.entity.Pet;
import com.pet.petapi.repository.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PetService {

    @Autowired
    private PetRepository petRepository;

    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    public Optional<Pet> getPetById(Integer id) {
        return petRepository.findById(id);
    }

    public Pet createPet(Pet pet) {
        return petRepository.save(pet);
    }

    public Pet updatePet(Integer id, Pet pet) {
        pet.setIdPet(id);
        return petRepository.save(pet);
    }

    public void deletePet(Integer id) {
        petRepository.deleteById(id);
    }
}