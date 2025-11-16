package tn.esprit.station_ski.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.station_ski.entites.Skieur;
import tn.esprit.station_ski.services.SkieurService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/skieurs")
public class SkieurController {

    private SkieurService skieurService;

    @PostMapping
    public Skieur addSkieur(@RequestBody Skieur skieur) {
        return skieurService.addSkieur(skieur);
    }

    @PutMapping
    public Skieur updateSkieur(@RequestBody Skieur skieur) {
        return skieurService.updateSkieur(skieur);
    }

    @GetMapping
    public List<Skieur> getSkieurs() {
        return skieurService.getSkieurs();
    }

    @GetMapping("/{numSkieur}")
    public Skieur getSkieur(@PathVariable Long numSkieur) {
        return skieurService.getSkieur(numSkieur);
    }

    @DeleteMapping("/{numSkieur}")
    public void deleteSkieur(@PathVariable Long numSkieur) {
        skieurService.deleteSkieur(numSkieur);
    }
}