package tn.esprit.station_ski.services;

import tn.esprit.station_ski.entites.Skieur;

import java.util.List;

public interface SkieurService {
    Skieur addSkieur(Skieur skieur);
    Skieur updateSkieur(Skieur skieur);
    List<Skieur> getSkieurs();
    Skieur getSkieur(Long numSkieur);
    void deleteSkieur(Long numSkieur);
}