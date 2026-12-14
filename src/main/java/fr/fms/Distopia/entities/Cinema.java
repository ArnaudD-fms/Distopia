package fr.fms.Distopia.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class Cinema {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Le nom est obligatoire")
    private String name;

    @NotBlank(message="L'adresse est obligatoire")
    private String address;

    @NotNull(message="La ville est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "city_id")
    @ToString.Exclude
    private City city;

    public Cinema(String name, String address, City city) {
        this.name = name;
        this.address = address;
        this.city = city;
    }
}