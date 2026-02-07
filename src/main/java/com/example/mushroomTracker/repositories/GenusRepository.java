package com.example.mushroomTracker.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mushroomTracker.models.Genus;

public interface GenusRepository extends JpaRepository<Genus, Integer> { }

