package tn.esprit.station_ski.services;

import tn.esprit.station_ski.entites.Piste;

import java.util.List;

public interface PisteService {
 List<Piste> retrieveAllPistes();
 Piste addPiste(Piste  piste);
 Piste updatePiste (Piste piste);
 Piste retrievePiste (Long numPiste);


}
