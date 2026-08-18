package com.example.demo.service;

import com.example.demo.entity.Species;

import java.util.List;

public interface SpeciesService {
    List<Species> getAll();
    Species getById(Long id);
    Species save(Species species);
    void delete(Long id);
}
