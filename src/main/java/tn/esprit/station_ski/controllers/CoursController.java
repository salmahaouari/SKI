package tn.esprit.station_ski.controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.station_ski.entites.Cours;
import tn.esprit.station_ski.entites.TypeCours;
import tn.esprit.station_ski.entites.Support;
import tn.esprit.station_ski.services.CoursService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/cours")
public class CoursController {

    private  CoursService coursService;

    @PostMapping
    public Cours addCours(@RequestBody Cours cours) {
        return coursService.addCours(cours);
    }

    @PutMapping
    public Cours updateCours(@RequestBody Cours cours) {
        return coursService.updateCours(cours);
    }

    @GetMapping
    public List<Cours> getCours() {
        return coursService.getCours();
    }

    @GetMapping("/{numCours}")
    public Cours getCours(@PathVariable Long numCours) {
        return coursService.getCours(numCours);
    }

    @DeleteMapping("/{numCours}")
    public void deleteCours(@PathVariable Long numCours) {
        coursService.deleteCours(numCours);
    }
}