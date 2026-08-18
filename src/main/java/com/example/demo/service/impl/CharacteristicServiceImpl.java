package com.example.demo.service.impl;

import com.example.demo.entity.Characteristic;
import com.example.demo.repository.CharacteristicRepository;
import com.example.demo.service.CharacteristicService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CharacteristicServiceImpl implements CharacteristicService {

    private final CharacteristicRepository repo;

    public CharacteristicServiceImpl(CharacteristicRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Characteristic> getAll() {
        return repo.findAll();
    }

    @Override
    public Characteristic getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Characteristic not found: " + id));
    }

    @Override
    public Characteristic save(Characteristic characteristic) {
        return repo.save(characteristic);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
