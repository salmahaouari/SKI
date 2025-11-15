package tn.esprit.station_ski.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.station_ski.entites.Skieur;
import tn.esprit.station_ski.repositories.SkieurRepository;
import java.util.List;

@AllArgsConstructor
@Service
public class SkieurServiceImpl implements SkieurService {

    private SkieurRepository skieurRepository;

    @Override
    public Skieur addSkieur(Skieur skieur) {
        return skieurRepository.save(skieur);
    }

    @Override
    public Skieur updateSkieur(Skieur skieur) {
        return skieurRepository.save(skieur);
    }

    @Override
    public List<Skieur> getSkieurs() {
        return skieurRepository.findAll();
    }

    @Override
    public Skieur getSkieur(Long numSkieur) {
        return skieurRepository.findById(numSkieur).orElseThrow();
    }

    @Override
    public void deleteSkieur(Long numSkieur) {
        skieurRepository.deleteById(numSkieur);
    }
}