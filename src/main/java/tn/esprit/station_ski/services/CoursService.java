package tn.esprit.station_ski.services;

import tn.esprit.station_ski.entites.Cours;
import java.util.List;

public interface CoursService {
    Cours addCours(Cours cours);
    Cours updateCours(Cours cours);
    List<Cours> retriveveAllCours();
    Cours retriveveCours(Long numCours);
}