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
public class Cours {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numCours;

    private Integer niveau;

    @Enumerated(EnumType.STRING)
    private TypeCours typeCours;

    @Enumerated(EnumType.STRING)
    private Support support;

    private Float prix;
    private Integer creneau;

    // Relations
    @ManyToOne
    @JoinColumn(name = "moniteur_id")
    private Moniteur moniteur;

    @ManyToOne
    @JoinColumn(name = "piste_id")
    private Piste piste;
    @OneToMany(mappedBy = "cours")
    private List<Inscription> inscriptions;



}