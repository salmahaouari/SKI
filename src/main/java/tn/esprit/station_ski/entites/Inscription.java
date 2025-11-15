package tn.esprit.station_ski.entites;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode
@Builder
public class Inscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numeroInscription ;
    private Integer numSemaine ;


    @ManyToOne
    @JoinColumn(name = "skieur_id")
    private Skieur skieur;

    @ManyToOne
    @JoinColumn(name = "cours_id")
    private Cours cours;
}
