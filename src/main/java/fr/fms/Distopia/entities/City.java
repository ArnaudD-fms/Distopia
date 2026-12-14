package fr.fms.Distopia.entities;

import jakarta.persistence.*;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class City {

    @Id @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Le nom est obligatoire")
    private String name;

    @NotBlank(message="Le département est obligatoire")
    private String department;

    public City(String name, String department) {
        this.name = name;
        this.department = department;
    }
}
