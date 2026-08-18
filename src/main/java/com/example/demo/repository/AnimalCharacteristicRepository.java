package com.example.demo.repository;

import com.example.demo.entity.AnimalCharacteristic;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnimalCharacteristicRepository extends JpaRepository<AnimalCharacteristic, Long> {
}
