package fr.fms.Distopia.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

/**
 * Représente un film dans l'application.
 *
 * <p>
 * Un film est caractérisé par son nom et son synopsis.
 * Il peut être associé à une séance de projection.
 * </p>
 *
 * @see CinemaScreening
 */
@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class Film {

    /**
     * Identifiant unique du film.
     */
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nom du film
     */
    @NotBlank(message="Le nom est obligatoire")
    private String name;

    /**
     * Synopsis du film.
     */
    @Column(columnDefinition = "TEXT")
    private String synopsis;

    /**
     * Instance un film avec son nom et son synopsis
     *
     * @param name nom du film.
     * @param synopsis synopsis du film.
     */
    public Film(String name, String synopsis) {
        this.name = name;
        this.synopsis = synopsis;
    }
}