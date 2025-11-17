package tn.esprit.station_ski.services;

import jakarta.servlet.Registration;
import tn.esprit.station_ski.entites.Inscription;

public interface InscriptionService {
        Inscription addRegistrationAndAssignToSkier(Registration registration, Long numSkier);

    Inscription assignRegistrationToCourse(Long numRegistration, Long numCourse);

}