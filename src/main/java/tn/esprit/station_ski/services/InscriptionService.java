package tn.esprit.station_ski.services;

import tn.esprit.station_ski.entites.Inscription;
import java.util.List;

public interface InscriptionService {
    Inscription addInscription(Inscription inscription);
    Inscription updateInscription(Inscription inscription);
    List<Inscription> getInscriptions();
    Inscription getInscription(Long numInscription);
    void deleteInscription(Long numInscription);
}