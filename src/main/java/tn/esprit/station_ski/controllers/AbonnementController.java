package tn.esprit.station_ski.controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.station_ski.entites.Abonnement;
import tn.esprit.station_ski.entites.TypeAbonnement;
import tn.esprit.station_ski.services.AbonnementService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/abonnements")
public class AbonnementController {

    private  AbonnementService abonnementService;

    @PostMapping
    public Abonnement addAbonnement(@RequestBody Abonnement abonnement) {
        return abonnementService.addAbonnement(abonnement);
    }

    @PutMapping
    public Abonnement updateAbonnement(@RequestBody Abonnement abonnement) {
        return abonnementService.updateAbonnement(abonnement);
    }

    @GetMapping
    public List<Abonnement> getAbonnements() {
        return abonnementService.getAbonnements();
    }

    @GetMapping("/{numAbon}")
    public Abonnement getAbonnement(@PathVariable Long numAbon) {
        return abonnementService.getAbonnement(numAbon);
    }

    @DeleteMapping("/{numAbon}")
    public void deleteAbonnement(@PathVariable Long numAbon) {
        abonnementService.deleteAbonnement(numAbon);
    }
}