package com.example.demo.service;

import com.example.demo.entity.AnimalCharacteristic;

import java.util.List;

public interface AnimalCharacteristicService {
    List<AnimalCharacteristic> getAll();
    AnimalCharacteristic getById(Long id);
    AnimalCharacteristic save(AnimalCharacteristic link);
    void delete(Long id);
}
