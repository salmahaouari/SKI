package tn.esprit.station_ski.services;

import jakarta.servlet.Registration;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.station_ski.entites.Cours;
import tn.esprit.station_ski.entites.Inscription;
import tn.esprit.station_ski.entites.Skieur;
import tn.esprit.station_ski.repositories.CoursRepository;
import tn.esprit.station_ski.repositories.InscriptionRepository;
import tn.esprit.station_ski.repositories.SkieurRepository;

@AllArgsConstructor
@Service
public class InscriptionServiceImpl implements InscriptionService {


    private final InscriptionRepository inscriptionRepository;
    private final CoursRepository coursRepository;
private final SkieurRepository skieurRepository;
    @Override
    public Inscription addRegistrationAndAssignToSkier(Registration registration, Long numSkier) {
        Skieur skieur =skieurRepository.findById(numSkier)
                .orElseThrow(() -> new RuntimeException("Skieur non trouvé avec l'ID: " + numSkier));

        inscription.setSkieur(skieur);

        return inscriptionRepository.save(inscription);
    }

    @Override
    public Inscription assignRegistrationToCourse(Long numRegistration, Long numCourse) {

        Inscription inscription = inscriptionRepository.findById(numRegistration).orElseThrow(() -> new RuntimeException("Inscription non trouvée avec l'ID: " +numRegistration));

        Cours cours = coursRepository.findById(numCourse).orElseThrow(() -> new RuntimeException("Cours non trouvé avec l'ID: " + numCourse));

        inscription.setCours(cours);

        return inscriptionRepository.save(inscription);
    }

    }
