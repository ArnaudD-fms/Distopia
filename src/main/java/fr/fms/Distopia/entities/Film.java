package fr.fms.Distopia.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class Film {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Le nom est obligatoire")
    private String name;

    @Column(columnDefinition = "TEXT")
    private String synopsis;

    public Film(String name, String synopsis) {
        this.name = name;
        this.synopsis = synopsis;
    }
}