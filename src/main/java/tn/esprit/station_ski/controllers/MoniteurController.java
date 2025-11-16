package tn.esprit.station_ski.controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.station_ski.entites.Moniteur;
import tn.esprit.station_ski.services.MoniteurService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/moniteurs")
public class MoniteurController {

    private  MoniteurService moniteurService;

    @PostMapping
    public Moniteur addMoniteur(@RequestBody Moniteur moniteur) {
        return moniteurService.addMoniteur(moniteur);
    }

    @PutMapping
    public Moniteur updateMoniteur(@RequestBody Moniteur moniteur) {
        return moniteurService.updateMoniteur(moniteur);
    }

    @GetMapping
    public List<Moniteur> getMoniteurs() {
        return moniteurService.getMoniteurs();
    }

    @GetMapping("/{numMoniteur}")
    public Moniteur getMoniteur(@PathVariable Long numMoniteur) {
        return moniteurService.getMoniteur(numMoniteur);
    }

    @DeleteMapping("/{numMoniteur}")
    public void deleteMoniteur(@PathVariable Long numMoniteur) {
        moniteurService.deleteMoniteur(numMoniteur);
    }
}