package com.example.demo.controller;

import com.example.demo.entity.Species;
import com.example.demo.service.SpeciesService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SpeciesController {

    private final SpeciesService speciesService;

    public SpeciesController(SpeciesService speciesService) {
        this.speciesService = speciesService;
    }

    @GetMapping("/species")
    public String list(Model model) {
        model.addAttribute("species", speciesService.getAll());
        return "species";
    }

    @GetMapping({"/species/new", "/species/add"})
    public String createForm(Model model) {
        model.addAttribute("speciesObj", new Species());
        return "create_species";
    }

    @PostMapping("/species")
    public String save(@ModelAttribute("speciesObj") Species species) {
        speciesService.save(species);
        return "redirect:/species";
    }

    @GetMapping({"/species/{id}/edit", "/species/edit/{id}"})
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("speciesObj", speciesService.getById(id));
        return "edit_species";
    }

    @PostMapping({"/species/{id}", "/species/update/{id}"})
    public String update(@PathVariable Long id, @ModelAttribute("speciesObj") Species form) {
        Species db = speciesService.getById(id);
        db.setName(form.getName());
        speciesService.save(db);
        return "redirect:/species";
    }

    @GetMapping({"/species/{id}/delete", "/species/delete/{id}"})
    public String delete(@PathVariable Long id) {
        speciesService.delete(id);
        return "redirect:/species";
    }
}
