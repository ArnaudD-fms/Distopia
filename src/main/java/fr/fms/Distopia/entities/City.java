package fr.fms.Distopia.entities;

import jakarta.persistence.*;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

/**
 * Représente une ville française dans l'application.
 *
 * <p>
 * Une ville est caractérisée par son nom et son département.
 * Elle peut accueillir plusieurs cinémas.
 * </p>
 *
 * @see Cinema
 */
@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class City {

    /**
     * Identifiant unique de la ville.
     */
    @Id @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

    /**
     * Nom de la ville.
     */
    @NotBlank(message="Le nom est obligatoire")
    private String name;

    /**
     * Code du département auquel appartient la ville.
     */
    @NotBlank(message="Le département est obligatoire")
    private String department;

    /**
     * Instancie une ville avec son nom et son code de département
     *
     * @param name nom de la ville.
     * @param department code du département auquel appartient la ville.
     */
    public City(String name, String department) {
        this.name = name;
        this.department = department;
    }
}
