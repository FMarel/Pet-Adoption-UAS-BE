package com.pet.petapi.service;

import com.pet.petapi.entity.Rescue;
import com.pet.petapi.repository.RescueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import com.pet.petapi.entity.Pet;
import com.pet.petapi.repository.PetRepository;

@Service
public class RescueService {

    @Autowired
    private RescueRepository rescueRepository;
    @Autowired
    private PetRepository petRepository;

    public List<Rescue> getAllRescues() {

    List<Rescue> rescues = rescueRepository.findAll();

    for (Rescue rescue : rescues) {

        Pet pet = rescue.getPet();

        if (pet != null) {
            rescue.setNamaPet(pet.getNamaPet());
            rescue.setJenisPet(pet.getJenisPet());
        }
    }

    return rescues;
}

    public Optional<Rescue> getRescueById(Integer id) {
        return rescueRepository.findById(id);
    }

    public Rescue createRescue(Rescue rescue) {
        return rescueRepository.save(rescue);
    }
}