package com.example.mushroomTracker.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mushroomTracker.models.Species;

public interface SpeciesRepository extends JpaRepository<Species, Integer> { }