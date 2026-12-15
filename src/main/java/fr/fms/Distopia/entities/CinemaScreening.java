package fr.fms.Distopia.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class CinemaScreening {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message="La date et l'heure sont obligatoires")
    private LocalDateTime startTime;

    @NotNull(message="Le cinéma est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cinema_id")
    @ToString.Exclude
    private Cinema cinema;

    @NotNull(message="Le film est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "film_id")
    @ToString.Exclude
    private Film film;

    public CinemaScreening(LocalDateTime startTime, Cinema cinema, Film film) {
        this.startTime = startTime;
        this.cinema = cinema;
        this.film = film;
    }
}