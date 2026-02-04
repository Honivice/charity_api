package com.example.charityapi.controller;

import com.example.charityapi.model.donor;
import com.example.charityapi.repository.DonorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donors")
public class DonorController {

    @Autowired
    private DonorRepository donorRepository;

    @GetMapping
    public List<donor> getAllDonors() {
        return donorRepository.findAll();
    }

    @PostMapping
    public donor createDonor(@RequestBody donor donor) {
        return donorRepository.save(donor);
    }

    @GetMapping("/{id}")
    public donor getDonorById(@PathVariable Long id) {
        return donorRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteDonor(@PathVariable Long id) {
        donorRepository.deleteById(id);
    }
}
