package com.example.demo.service;

import com.example.demo.entity.Characteristic;

import java.util.List;

public interface CharacteristicService {
    List<Characteristic> getAll();
    Characteristic getById(Long id);
    Characteristic save(Characteristic characteristic);
    void delete(Long id);
}
