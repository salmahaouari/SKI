package tn.esprit.station_ski.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.station_ski.entites.Piste;

import java.util.List;

@Repository
public interface PisteRepository extends JpaRepository<Piste, Long> {

}