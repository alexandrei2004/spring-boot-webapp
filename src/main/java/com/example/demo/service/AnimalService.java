package com.example.demo.service;

import com.example.demo.entity.Animal;

import java.util.List;

public interface AnimalService {
    List<Animal> getAll();
    Animal getById(Long id);
    Animal save(Animal animal);
    void delete(Long id);
}
