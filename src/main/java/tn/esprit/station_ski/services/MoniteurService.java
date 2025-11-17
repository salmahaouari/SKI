package tn.esprit.station_ski.services;

import tn.esprit.station_ski.entites.Moniteur;
import java.util.List;

public interface MoniteurService {
    Moniteur addMoniteur(Moniteur moniteur);

    List<Moniteur> retrieveAllMoniteurs();


    Moniteur updateMoniteur(Moniteur moniteur);

    Moniteur retrieveMoniteur(Long numMoniteur);
    Moniteur addInstructorAndAssignToCourse(Moniteur moniteur, Long numCourse);

}