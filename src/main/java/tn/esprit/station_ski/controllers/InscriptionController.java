package tn.esprit.station_ski.controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.station_ski.entites.Inscription;
import tn.esprit.station_ski.services.InscriptionService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/inscriptions")
public class InscriptionController {

    private  InscriptionService inscriptionService;

    @PostMapping
    public Inscription addInscription(@RequestBody Inscription inscription) {
        return inscriptionService.addInscription(inscription);
    }

    @PutMapping
    public Inscription updateInscription(@RequestBody Inscription inscription) {
        return inscriptionService.updateInscription(inscription);
    }

    @GetMapping
    public List<Inscription> getInscriptions() {
        return inscriptionService.getInscriptions();
    }

    @GetMapping("/{numInscription}")
    public Inscription getInscription(@PathVariable Long numInscription) {
        return inscriptionService.getInscription(numInscription);
    }

    @DeleteMapping("/{numInscription}")
    public void deleteInscription(@PathVariable Long numInscription) {
        inscriptionService.deleteInscription(numInscription);
    }
}