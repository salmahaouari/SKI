package tn.esprit.station_ski.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.station_ski.entites.Cours;
import tn.esprit.station_ski.services.CoursService;

import java.util.List;

@RestController
@RequestMapping("/api/cours")
public class CoursController {

    public CoursController(CoursService coursService) {
        this.coursService = coursService;
    }

    @Autowired
private final CoursService coursService;

    @GetMapping("/allcours")
    public List<Cours> getAllCours() {
        return coursService.retriveveAllCours();
    }
    @PostMapping("/addcours")
    public Cours addCours(@RequestBody Cours cours) {
        return coursService.addCours(cours);
    }

    @PutMapping("/UpdateCours")
    public Cours updateCours(@RequestBody Cours cours) {
        return coursService.updateCours(cours);
    }



    @GetMapping("/getById/{numCours}")
    public Cours retrive(@PathVariable Long numCours) {
        return coursService.retriveveCours(numCours);
    }

}