package tn.esprit.station_ski.services;

import tn.esprit.station_ski.entites.Piste;

import java.util.List;

public interface PisteService {
 Piste addPiste(Piste piste);
 Piste updatePiste(Piste piste);
 List<Piste> getPistes();
 Piste getPiste(Long numPiste);
 void deletePiste(Long numPiste);


}
