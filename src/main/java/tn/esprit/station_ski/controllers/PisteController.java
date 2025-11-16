package tn.esprit.station_ski.controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.station_ski.entites.Piste;
import tn.esprit.station_ski.services.PisteService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/pistes")
public class PisteController {

    private  PisteService pisteService;

    @PostMapping
    public Piste addPiste(@RequestBody Piste piste) {
        return pisteService.addPiste(piste);
    }

    @PutMapping
    public Piste updatePiste(@RequestBody Piste piste) {
        return pisteService.updatePiste(piste);
    }

    @GetMapping
    public List<Piste> getPistes() {
        return pisteService.getPistes();
    }

    @GetMapping("/{numPiste}")
    public Piste getPiste(@PathVariable Long numPiste) {
        return pisteService.getPiste(numPiste);
    }

    @DeleteMapping("/{numPiste}")
    public void deletePiste(@PathVariable Long numPiste) {
        pisteService.deletePiste(numPiste);
    }
}