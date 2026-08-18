package com.example.demo.service.impl;

import com.example.demo.entity.AnimalCharacteristic;
import com.example.demo.repository.AnimalCharacteristicRepository;
import com.example.demo.service.AnimalCharacteristicService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalCharacteristicServiceImpl implements AnimalCharacteristicService {

    private final AnimalCharacteristicRepository repo;

    public AnimalCharacteristicServiceImpl(AnimalCharacteristicRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<AnimalCharacteristic> getAll() {
        return repo.findAll();
    }

    @Override
    public AnimalCharacteristic getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Link not found: " + id));
    }

    @Override
    public AnimalCharacteristic save(AnimalCharacteristic link) {
        return repo.save(link);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
