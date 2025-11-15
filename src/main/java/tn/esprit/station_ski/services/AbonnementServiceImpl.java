package tn.esprit.station_ski.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.station_ski.entites.Abonnement;
import tn.esprit.station_ski.repositories.AbonnementRepository;
import java.util.List;

@AllArgsConstructor
@Service
public class AbonnementServiceImpl implements AbonnementService {

    private AbonnementRepository abonnementRepository;

    @Override
    public Abonnement addAbonnement(Abonnement abonnement) {
        return abonnementRepository.save(abonnement);
    }

    @Override
    public Abonnement updateAbonnement(Abonnement abonnement) {
        return abonnementRepository.save(abonnement);
    }

    @Override
    public List<Abonnement> getAbonnements() {
        return abonnementRepository.findAll();
    }

    @Override
    public Abonnement getAbonnement(Long numAbon) {
        return abonnementRepository.findById(numAbon).orElseThrow();
    }

    @Override
    public void deleteAbonnement(Long numAbon) {
        abonnementRepository.deleteById(numAbon);
    }
}