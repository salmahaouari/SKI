package tn.esprit.station_ski.services;

import tn.esprit.station_ski.entites.Skieur;

import java.util.List;

public interface SkieurService {
    List<Skieur> retrieveAllSkieurs();

    Skieur addSkieur(Skieur skieur);

    void removeSkieur(Long numSkieur);

    Skieur retrieveSkieur(Long numSkieur);
}