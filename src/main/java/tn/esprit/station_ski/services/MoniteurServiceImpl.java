package tn.esprit.station_ski.services;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.station_ski.entites.Cours;
import tn.esprit.station_ski.entites.Moniteur;
import tn.esprit.station_ski.repositories.CoursRepository;
import tn.esprit.station_ski.repositories.MoniteurRepository;

import java.util.List;

@AllArgsConstructor
@Service
public class MoniteurServiceImpl implements MoniteurService {

    private MoniteurRepository moniteurRepository;
    private CoursRepository coursRepository;

    @Override
    public Moniteur addMoniteur(Moniteur moniteur) {
        return moniteurRepository.save(moniteur);
    }

    @Override
    public List<Moniteur> retrieveAllMoniteurs() {
        return moniteurRepository.findAll();

    }





    @Override
    public Moniteur updateMoniteur(Moniteur moniteur) {
        return moniteurRepository.save(moniteur);

    }

    @Override
    public Moniteur retrieveMoniteur(Long numMoniteur) {
        return moniteurRepository.findById(numMoniteur).orElseThrow();
    }

    @Override
    @Transactional
    public Moniteur addInstructorAndAssignToCourse(Moniteur moniteur, Long numCours) {
        Cours cours = coursRepository.findById(numCours).orElseThrow(() -> new RuntimeException("Cours non trouvé avec ID: " + numCours));
moniteur.getCours().add(cours);
        cours.setMoniteur(moniteur);


        return moniteurRepository.save(moniteur);
    }


}