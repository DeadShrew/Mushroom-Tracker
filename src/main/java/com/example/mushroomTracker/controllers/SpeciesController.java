package com.example.mushroomTracker.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.mushroomTracker.models.Genus;
import com.example.mushroomTracker.models.Species;
import com.example.mushroomTracker.repositories.GenusRepository;
import com.example.mushroomTracker.repositories.SpeciesRepository;

@Controller
@RequestMapping("/species")
public class SpeciesController {

    private final SpeciesRepository speciesRepository;

    public SpeciesController(SpeciesRepository speciesRepository) {
        this.speciesRepository = speciesRepository;
    }

    // GET: Show all genus on the page
    @GetMapping
    public String listSpecies(Model model) {
        model.addAttribute("speciesList", speciesRepository.findAll());
        model.addAttribute("newSpecies", new Species()); // empty object for form binding
        return "species"; // Thymeleaf template name: genus.html
    }

    // POST: Add a new genus from the form
    @PostMapping
    public String addSpecies(@ModelAttribute("newGenus") Species species) {
        speciesRepository.save(species);
        return "redirect:/species"; // redirect to GET after saving
    }
}
