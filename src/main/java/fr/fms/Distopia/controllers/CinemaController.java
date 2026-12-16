package fr.fms.Distopia.controllers;

import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.services.CinemaService;
import fr.fms.Distopia.services.CityService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hibernate.TransientPropertyValueException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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

    /**
     * Affiche le formulaire d'ajout d'un cinéma.
     *
     * @param model modèle contenant les données de la vue
     * @return formulaire de gestion d'un cinéma
     */
    @GetMapping("/add")
    public String addCinema(Model model) {
        model.addAttribute("cinema", new Cinema());
        model.addAttribute("cities", cityService.getAllCities());

        return "cinemas/form";
    }

    /**
     * Affiche le formulaire de modification d'un cinéma.
     *
     * @param id identifiant du cinéma à modifier
     * @param model modèle contenant les données de la vue
     * @param redirectAttributes attributs transmis après redirection
     * @return formulaire de modification ou redirection en cas d'erreur
     */
    @GetMapping("/edit/{id}")
    public String editCinema(@PathVariable("id") Long id,
                             Model model,
                             RedirectAttributes redirectAttributes) {

        try {
            model.addAttribute("cinema", cinemaService.getCinemaById(id));
            model.addAttribute("cities", cityService.getAllCities());

            return "cinemas/form";

        } catch (EntityNotFoundException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());

            return "redirect:/cinemas";
        }
    }

    /**
     * Enregistre un nouveau cinéma ou modifie un cinéma existant.
     *
     * @param cinema cinéma issu du formulaire
     * @param bindingResult résultat de la validation
     * @param model modèle contenant les données de la vue
     * @param redirectAttributes attributs transmis après redirection
     * @return redirection vers la liste ou formulaire en cas d'erreur
     */
    @PostMapping("/save")
    public String saveCity(@Valid @ModelAttribute("cinema") Cinema cinema,
                           BindingResult bindingResult,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("cities", cityService.getAllCities());

            return "cinemas/form";
        }

        try {
            cinemaService.saveCinema(cinema);

            redirectAttributes.addFlashAttribute("success", "Le cinéma a été enregistré avec succès");

        } catch (EntityNotFoundException | IllegalArgumentException e) {
            bindingResult.reject("cinema.invalid", e.getMessage());

            model.addAttribute("cities", cityService.getAllCities());

            return "cinemas/form";
        }

        return "redirect:/cinemas";
    }

    /**
     * Supprime un cinéma à partir de son identifiant.
     *
     * @param id identifiant du cinéma à supprimer
     * @param redirectAttributes attributs transmis après redirection
     * @return redirection vers la liste des cinémas
     */
    @PostMapping("/delete/{id}")
    public String deleteCinema(@PathVariable("id") Long id,
                             RedirectAttributes redirectAttributes) {

        try {
            cinemaService.deleteCinema(id);

            redirectAttributes.addFlashAttribute(
                    "success", "Le cinéma a été supprimée avec succès");

        } catch (EntityNotFoundException | IllegalStateException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/cinemas";
    }
}
