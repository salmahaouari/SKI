package tn.esprit.station_ski.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.station_ski.entites.Cours;
import tn.esprit.station_ski.repositories.CoursRepository;
import java.util.List;

@AllArgsConstructor
@Service
public class CoursServiceImpl implements CoursService {

    private CoursRepository coursRepository;

    @Override
    public Cours addCours(Cours cours) {
        return coursRepository.save(cours);
    }

    @Override
    public Cours updateCours(Cours cours) {
        return coursRepository.save(cours);
    }

    @Override
    public List<Cours> retriveveAllCours() {
        return coursRepository.findAll();
    }




    @Override
    public Cours retriveveCours(Long numCours) {
return coursRepository.findById(numCours).orElseThrow();
    }


}