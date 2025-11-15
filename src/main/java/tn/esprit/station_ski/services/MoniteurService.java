package tn.esprit.station_ski.services;

import tn.esprit.station_ski.entites.Moniteur;
import java.util.List;

public interface MoniteurService {
    Moniteur addMoniteur(Moniteur moniteur);
    Moniteur updateMoniteur(Moniteur moniteur);
    List<Moniteur> getMoniteurs();
    Moniteur getMoniteur(Long numMoniteur);
    void deleteMoniteur(Long numMoniteur);
}