package fr.fms.Distopia.controllers;

import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.services.CinemaService;
import fr.fms.Distopia.services.CityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * Contrôleur chargé de gérer les interactions utilisateur
 * relatives à la gestion des cinémas.
 *
 * @see CinemaService
 * @see CityService
 */
@Controller
@RequestMapping("/cinemas")
@RequiredArgsConstructor
public class CinemaController {

    private final CinemaService cinemaService;
    private final CityService cityService;

    /**
     * Affiche la liste des cinémas avec la possibilité de filtrer
     * par ville et de rechercher par mot-clé.
     *
     * @param cityId identifiant facultatif de la ville
     * @param keyword mot-clé recherché
     * @param model modèle contenant les données de la vue
     * @return vue affichant la liste des cinémas
     */
    @GetMapping
    public String getAllCinemas(
            @RequestParam(name = "cityId", required = false) Long cityId,
            @RequestParam(name = "keyword", defaultValue = "") String keyword,
            Model model) {

        List<Cinema> cinemas;

        if (!keyword.isBlank()) {
            cinemas = cinemaService.searchCinemas(keyword);

            if (cityId != null) {
                cinemas = cinemas.stream()
                        .filter(cinema -> cinema.getCity().getId().equals(cityId))
                        .toList();
            }

        } else if (cityId != null) {
            cinemas = cinemaService.getCinemasByCityId(cityId);

        } else {
            cinemas = cinemaService.getAllCinemas();
        }

        model.addAttribute("cinemas", cinemas);
        model.addAttribute("cities", cityService.getAllCities());
        model.addAttribute("cityId", cityId);
        model.addAttribute("keyword", keyword);

        return "cinemas/list";
    }
}
