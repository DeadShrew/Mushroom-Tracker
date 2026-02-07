package com.example.mushroomTracker.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.mushroomTracker.models.Genus;
import com.example.mushroomTracker.repositories.GenusRepository;

@Controller
@RequestMapping("/genus")
public class GenusController {

    private final GenusRepository genusRepository;

    public GenusController(GenusRepository genusRepository) {
        this.genusRepository = genusRepository;
    }

    // GET: Show all genus on the page
    @GetMapping
    public String listGenus(Model model) {
        model.addAttribute("genusList", genusRepository.findAll());
        model.addAttribute("newGenus", new Genus()); // empty object for form binding
        return "genus"; // Thymeleaf template name: genus.html
    }

    // POST: Add a new genus from the form
    @PostMapping
    public String addGenus(@ModelAttribute("newGenus") Genus genus) {
        genusRepository.save(genus);
        return "redirect:/genus"; // redirect to GET after saving
    }
}
