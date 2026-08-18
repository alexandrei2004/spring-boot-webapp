package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "characteristic")
public class Characteristic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idcharacteristic")
    private Long idcharacteristic;

    @Column(name = "name", nullable = false)
    private String name;

    public Long getIdcharacteristic() {
        return idcharacteristic;
    }

    public void setIdcharacteristic(Long idcharacteristic) {
        this.idcharacteristic = idcharacteristic;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
