package tn.esprit.station_ski.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.station_ski.entites.Inscription;
import tn.esprit.station_ski.repositories.InscriptionRepository;
import java.util.List;

@AllArgsConstructor
@Service
public class InscriptionServiceImpl implements InscriptionService {

    private InscriptionRepository inscriptionRepository;

    @Override
    public Inscription addInscription(Inscription inscription) {
        return inscriptionRepository.save(inscription);
    }

    @Override
    public Inscription updateInscription(Inscription inscription) {
        return inscriptionRepository.save(inscription);
    }

    @Override
    public List<Inscription> getInscriptions() {
        return inscriptionRepository.findAll();
    }

    @Override
    public Inscription getInscription(Long numInscription) {
        return inscriptionRepository.findById(numInscription).orElseThrow();
    }

    @Override
    public void deleteInscription(Long numInscription) {
        inscriptionRepository.deleteById(numInscription);
    }
}