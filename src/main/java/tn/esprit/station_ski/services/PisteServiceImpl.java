package tn.esprit.station_ski.services;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.station_ski.entites.Piste;
import tn.esprit.station_ski.repositories.PisteRepository;
import tn.esprit.station_ski.services.PisteService;

import java.util.List;

@AllArgsConstructor
@Service
public class PisteServiceImpl implements PisteService {

    private PisteRepository pisteRepository;

    @Override
    public Piste addPiste(Piste piste) {
        return pisteRepository.save(piste);
    }

    @Override
    public Piste updatePiste(Piste piste) {
        return pisteRepository.save(piste);
    }

    @Override
    public List<Piste> getPistes() {
        return pisteRepository.findAll();
    }

    @Override
    public Piste getPiste(Long numPiste) {
        return pisteRepository.findById(numPiste).orElseThrow();
    }

    @Override
    public void deletePiste(Long numPiste) {
        pisteRepository.deleteById(numPiste);
    }
}