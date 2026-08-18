package com.example.demo.service.impl;

import com.example.demo.entity.Animal;
import com.example.demo.repository.AnimalRepository;
import com.example.demo.service.AnimalService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalServiceImpl implements AnimalService {

    private final AnimalRepository repo;

    public AnimalServiceImpl(AnimalRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Animal> getAll() {
        return repo.findAll();
    }

    @Override
    public Animal getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Animal not found: " + id));
    }

    @Override
    public Animal save(Animal animal) {
        return repo.save(animal);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
