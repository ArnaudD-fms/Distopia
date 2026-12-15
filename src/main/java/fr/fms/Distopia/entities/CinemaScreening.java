package fr.fms.Distopia.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Représente une séance de projection
 *
 * <p>
 * Une séance de projection est caractérisée par sa date et heure de projection.
 * Elle associe un film avec un cinéma
 * </p>
 *
 * @see Cinema
 * @see Film
 */
@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class CinemaScreening {

    /**
     * Identifiant unique du cinéma
     */
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Date et heure de la séance de projection
     */
    @NotNull(message="La date et l'heure sont obligatoires")
    private LocalDateTime startTime;

    /**
     * Cinéma dans lequel a lieu la séance de projection
     */
    @NotNull(message="Le cinéma est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cinema_id")
    @ToString.Exclude
    private Cinema cinema;

    /**
     * Film projeté lors de la séance de projection
     */
    @NotNull(message="Le film est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "film_id")
    @ToString.Exclude
    private Film film;

    /**
     * Instancie une séance de projection avec sa date et heure, son cinéma et son film.
     *
     * @param startTime date et heure de la séance de projection.
     * @param cinema cinéma dans lequel a lieu la séance de projection.
     * @param film film projeté lors de la séance de projection.
     */
    public CinemaScreening(LocalDateTime startTime, Cinema cinema, Film film) {
        this.startTime = startTime;
        this.cinema = cinema;
        this.film = film;
    }
}