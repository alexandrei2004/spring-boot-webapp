package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "animal_characteristic")
public class AnimalCharacteristic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idlink")
    private Long idlink;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "idanimal")
    private Animal animal;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "idcharacteristic")
    private Characteristic characteristic;

    public Long getIdlink() {
        return idlink;
    }

    public void setIdlink(Long idlink) {
        this.idlink = idlink;
    }

    public Animal getAnimal() {
        return animal;
    }

    public void setAnimal(Animal animal) {
        this.animal = animal;
    }

    public Characteristic getCharacteristic() {
        return characteristic;
    }

    public void setCharacteristic(Characteristic characteristic) {
        this.characteristic = characteristic;
    }
}
