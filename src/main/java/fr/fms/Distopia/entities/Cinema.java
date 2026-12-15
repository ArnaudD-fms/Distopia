package fr.fms.Distopia.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

/**
 * Représente un cinéma dans l'application.
 *
 * <p>
 * Un cinéma est caractérisé par son nom et son adresse.
 * Il est obligatoirement associé à une ville.
 * Un cinéma accueil des séances de projections.
 * </p>
 *
 * @see City
 * @see CinemaScreening
 */
@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class Cinema {

    /**
     * Identifiant unique du cinéma.
     */
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nom du cinéma.
     */
    @NotBlank(message="Le nom est obligatoire")
    private String name;

    /**
     * Adresse du cinéma.
     */
    @NotBlank(message="L'adresse est obligatoire")
    private String address;

    /**
     * Ville dans laquelle se trouve le cinéma.
     */
    @NotNull(message="La ville est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "city_id")
    @ToString.Exclude
    private City city;

    /**
     * Instance un cinéma avec son nom, son adresse, et sa ville
     *
     * @param name nom du cinéma.
     * @param address adresse du cinéma.
     * @param city ville dans laquelle se trouve le cinéma.
     */
    public Cinema(String name, String address, City city) {
        this.name = name;
        this.address = address;
        this.city = city;
    }
}