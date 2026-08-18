package com.example.demo.controller;

import com.example.demo.entity.Characteristic;
import com.example.demo.service.CharacteristicService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CharacteristicController {

    private final CharacteristicService characteristicService;

    public CharacteristicController(CharacteristicService characteristicService) {
        this.characteristicService = characteristicService;
    }

    @GetMapping("/characteristics")
    public String list(Model model) {
        model.addAttribute("characteristics", characteristicService.getAll());
        return "characteristics";
    }

    @GetMapping("/characteristics/new")
    public String createForm(Model model) {
        model.addAttribute("characteristic", new Characteristic());
        return "create_characteristic";
    }

    @PostMapping("/characteristics")
    public String save(@ModelAttribute("characteristic") Characteristic characteristic) {
        characteristicService.save(characteristic);
        return "redirect:/characteristics";
    }

    @GetMapping("/characteristics/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("characteristic", characteristicService.getById(id));
        return "edit_characteristic";
    }

    @PostMapping("/characteristics/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("characteristic") Characteristic form) {
        Characteristic db = characteristicService.getById(id);
        db.setName(form.getName());
        characteristicService.save(db);
        return "redirect:/characteristics";
    }

    @GetMapping("/characteristics/delete/{id}")
    public String delete(@PathVariable Long id) {
        characteristicService.delete(id);
        return "redirect:/characteristics";
    }
}
