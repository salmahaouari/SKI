package tn.esprit.station_ski.services;

import tn.esprit.station_ski.entites.Abonnement;
import java.util.List;

public interface AbonnementService {
    Abonnement addAbonnement(Abonnement abonnement);
    Abonnement updateAbonnement(Abonnement abonnement);
    List<Abonnement> getAbonnements();
    Abonnement getAbonnement(Long numAbon);
    void deleteAbonnement(Long numAbon);
}