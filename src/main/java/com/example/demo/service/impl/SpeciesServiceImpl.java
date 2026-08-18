package com.example.demo.service.impl;

import com.example.demo.entity.Species;
import com.example.demo.repository.SpeciesRepository;
import com.example.demo.service.SpeciesService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpeciesServiceImpl implements SpeciesService {

    private final SpeciesRepository repo;

    public SpeciesServiceImpl(SpeciesRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Species> getAll() {
        return repo.findAll();
    }

    @Override
    public Species getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Species not found: " + id));
    }

    @Override
    public Species save(Species species) {
        return repo.save(species);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
