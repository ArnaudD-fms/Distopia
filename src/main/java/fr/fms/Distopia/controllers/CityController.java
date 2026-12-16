package fr.fms.Distopia.controllers;

import fr.fms.Distopia.entities.City;
import fr.fms.Distopia.services.CityService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Contrôleur chargé de gérer les interactions utilisateur
 * relatives à la gestion des villes.
 *
 * @see CityService
 */
@Controller
@RequestMapping("/cities")
@RequiredArgsConstructor
public class CityController {

    private final CityService cityService;

    /**
     * Affiche la liste des villes enregistrées.
     *
     * @param model modèle contenant les données de la vue
     * @return vue affichant la liste des villes
     */
    @GetMapping
    public String getAllCities(Model model) {
        model.addAttribute("cities", cityService.getAllCities());

        return "cities/list";
    }

    /**
     * Affiche le formulaire d'ajout d'une ville.
     *
     * @param model modèle contenant les données de la vue
     * @return formulaire de gestion d'une ville
     */
    @GetMapping("/add")
    public String addCity(Model model) {
        model.addAttribute("city", new City());

        return "cities/form";
    }

    /**
     * Affiche le formulaire de modification d'une ville.
     *
     * @param id identifiant de la ville à modifier
     * @param model modèle contenant les données de la vue
     * @param redirectAttributes attributs transmis après redirection
     * @return formulaire de modification ou redirection en cas d'erreur
     */
    @GetMapping("/edit/{id}")
    public String editCity(@PathVariable("id") Long id,
                           Model model,
                           RedirectAttributes redirectAttributes) {

        try {
            model.addAttribute("city", cityService.getCityById(id));

            return "cities/form";

        } catch (EntityNotFoundException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());

            return "redirect:/cities";
        }
    }

    /**
     * Enregistre une nouvelle ville ou modifie une ville existante.
     *
     * @param city ville issue du formulaire
     * @param bindingResult résultat de la validation
     * @param redirectAttributes attributs transmis après redirection
     * @return redirection vers la liste ou formulaire en cas d'erreur
     */
    @PostMapping("/save")
    public String saveCity(@Valid @ModelAttribute("city") City city,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            return "cities/form";
        }

        try {
            cityService.saveCity(city);

            redirectAttributes.addFlashAttribute(
                    "success", "La ville a été enregistrée avec succès");

        } catch (EntityNotFoundException e) {
            bindingResult.reject("city.notFound", e.getMessage());

            return "cities/form";
        }

        return "redirect:/cities";
    }

    /**
     * Supprime une ville à partir de son identifiant.
     *
     * @param id identifiant de la ville à supprimer
     * @param redirectAttributes attributs transmis après redirection
     * @return redirection vers la liste des villes
     */
    @PostMapping("/delete/{id}")
    public String deleteCity(@PathVariable("id") Long id,
                             RedirectAttributes redirectAttributes) {

        try {
            cityService.deleteCity(id);

            redirectAttributes.addFlashAttribute(
                    "success", "La ville a été supprimée avec succès");

        } catch (EntityNotFoundException | IllegalStateException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/cities";
    }
}