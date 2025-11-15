package tn.esprit.station_ski.entites;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode
@Builder
public class Piste {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numPiste ;
    private String nomPiste;
    private String couleur;
    private Integer longueur;
    private Integer pente;

    @OneToMany(mappedBy = "piste")
    private List<Cours> cours;
}