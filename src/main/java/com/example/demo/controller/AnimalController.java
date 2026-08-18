package com.example.demo.controller;

import com.example.demo.entity.Animal;
import com.example.demo.service.AnimalService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AnimalController {

    private final AnimalService animalService;

    public AnimalController(AnimalService animalService) {
        this.animalService = animalService;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/animals")
    public String animals(Model model) {
        model.addAttribute("animals", animalService.getAll());
        return "animals";
    }

    @GetMapping("/animals/new")
    public String createAnimalForm(Model model) {
        model.addAttribute("animal", new Animal());
        return "create_animal";
    }

    @PostMapping("/animals")
    public String saveAnimal(@ModelAttribute("animal") Animal animal) {
        animalService.save(animal);
        return "redirect:/animals";
    }

    @GetMapping("/animals/edit/{id}")
    public String editAnimalForm(@PathVariable Long id, Model model) {
        model.addAttribute("animal", animalService.getById(id));
        return "edit_animal";
    }

    @PostMapping("/animals/update/{id}")
    public String updateAnimal(@PathVariable Long id, @ModelAttribute("animal") Animal form) {
        Animal db = animalService.getById(id);
        db.setName(form.getName());
        db.setBirthDate(form.getBirthDate());
        db.setSpecies(form.getSpecies());
        animalService.save(db);
        return "redirect:/animals";
    }

    @GetMapping("/animals/delete/{id}")
    public String deleteAnimal(@PathVariable Long id) {
        animalService.delete(id);
        return "redirect:/animals";
    }
}
