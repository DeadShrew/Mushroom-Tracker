package com.example.mushroomTracker.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.mushroomTracker.models.Genus;
import com.example.mushroomTracker.repositories.GenusRepository;
import com.example.mushroomTracker.repositories.SpeciesRepository;

@Controller
@RequestMapping("/genus")
public class GenusPageController {

    private final GenusRepository genusRepository;
    private final SpeciesRepository speciesRepository;

    public GenusPageController(GenusRepository genusRepository, SpeciesRepository speciesRepository) {
        this.genusRepository = genusRepository;
        this.speciesRepository = speciesRepository;
    }

    @GetMapping
    public String listGenus(Model model) {
        model.addAttribute("genusList", genusRepository.findAll());
        model.addAttribute("speciesList", speciesRepository.findAll());
        model.addAttribute("newGenus", new Genus()); 
        return "genus"; 
    }

    @PostMapping
    public String addGenus(@ModelAttribute("newGenus") Genus genus) {
        genusRepository.save(genus);
        return "redirect:/genus";
    }
}
