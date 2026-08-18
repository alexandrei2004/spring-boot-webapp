package com.example.demo.controller;

import com.example.demo.entity.Animal;
import com.example.demo.entity.AnimalCharacteristic;
import com.example.demo.entity.Characteristic;
import com.example.demo.service.AnimalCharacteristicService;
import com.example.demo.service.AnimalService;
import com.example.demo.service.CharacteristicService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AnimalCharacteristicController {

    private final AnimalCharacteristicService linkService;
    private final AnimalService animalService;
    private final CharacteristicService characteristicService;

    public AnimalCharacteristicController(AnimalCharacteristicService linkService,
                                          AnimalService animalService,
                                          CharacteristicService characteristicService) {
        this.linkService = linkService;
        this.animalService = animalService;
        this.characteristicService = characteristicService;
    }

    @GetMapping("/animal-characteristics")
    public String list(Model model) {
        model.addAttribute("links", linkService.getAll());
        return "animal_characteristics";
    }

    @GetMapping("/animal-characteristics/new")
    public String createForm(Model model) {
        model.addAttribute("link", new AnimalCharacteristic());
        model.addAttribute("animals", animalService.getAll());
        model.addAttribute("characteristics", characteristicService.getAll());
        return "create_animal_characteristic";
    }

    @PostMapping("/animal-characteristics")
    public String save(@RequestParam("idanimal") Long idanimal,
                       @RequestParam("idcharacteristic") Long idcharacteristic) {

        Animal animal = animalService.getById(idanimal);
        Characteristic characteristic = characteristicService.getById(idcharacteristic);

        AnimalCharacteristic link = new AnimalCharacteristic();
        link.setAnimal(animal);
        link.setCharacteristic(characteristic);

        linkService.save(link);
        return "redirect:/animal-characteristics";
    }

    @GetMapping("/animal-characteristics/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("link", linkService.getById(id));
        model.addAttribute("animals", animalService.getAll());
        model.addAttribute("characteristics", characteristicService.getAll());
        return "edit_animal_characteristic";
    }

    @PostMapping("/animal-characteristics/update/{id}")
    public String update(@PathVariable Long id,
                         @RequestParam("idanimal") Long idanimal,
                         @RequestParam("idcharacteristic") Long idcharacteristic) {

        AnimalCharacteristic db = linkService.getById(id);

        db.setAnimal(animalService.getById(idanimal));
        db.setCharacteristic(characteristicService.getById(idcharacteristic));

        linkService.save(db);
        return "redirect:/animal-characteristics";
    }

    @GetMapping("/animal-characteristics/delete/{id}")
    public String delete(@PathVariable Long id) {
        linkService.delete(id);
        return "redirect:/animal-characteristics";
    }
}
