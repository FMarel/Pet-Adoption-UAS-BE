package com.pet.petapi.controller;

import com.pet.petapi.entity.Rescue;
import com.pet.petapi.service.RescueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/rescues")
public class RescueController {

    @Autowired
    private RescueService rescueService;

    @GetMapping
    public List<Rescue> getAllRescues() {
        return rescueService.getAllRescues();
    }

    @GetMapping("/{id}")
    public Optional<Rescue> getRescueById(@PathVariable Integer id) {
        return rescueService.getRescueById(id);
    }

    @PostMapping
    public Rescue createRescue(@RequestBody Rescue rescue) {
        return rescueService.createRescue(rescue);
    }
}