package com.example.mushroomTracker.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.mushroomTracker.models.Species;
import com.example.mushroomTracker.models.Genus;
import com.example.mushroomTracker.repositories.GenusRepository;
import com.example.mushroomTracker.repositories.SpeciesRepository;

@Controller
@RequestMapping("/species")
public class SpeciesPageController {

    private final SpeciesRepository speciesRepository;
    private final GenusRepository genusRepository;

    public SpeciesPageController(SpeciesRepository speciesRepository, GenusRepository genusRepository) {
        this.speciesRepository = speciesRepository;
        this.genusRepository = genusRepository;
    }

    @GetMapping
    public String listSpecies(Model model) {
        model.addAttribute("speciesList", speciesRepository.findAll());
        model.addAttribute("genera", genusRepository.findAll());
        model.addAttribute("newSpecies", new Species()); 
        return "species"; 
    }

    @PostMapping
    public String addSpecies(@ModelAttribute("newSpecies") Species species, @RequestParam("genus") int id) {
        Genus g = genusRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid genus ID: " + id));
        species.setGenus(g);             // set bidirectional relationship
        speciesRepository.save(species); 
        return "redirect:/species";
    }
}
