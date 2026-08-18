package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "species")
public class Species {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idspecies")
    private Long idspecies;

    @Column(name = "name", nullable = false)
    private String name;

    public Long getIdspecies() {
        return idspecies;
    }

    public void setIdspecies(Long idspecies) {
        this.idspecies = idspecies;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
