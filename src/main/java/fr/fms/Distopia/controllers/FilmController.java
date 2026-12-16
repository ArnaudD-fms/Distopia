package fr.fms.Distopia.controllers;

import fr.fms.Distopia.entities.Film;
import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.services.FilmService;
import fr.fms.Distopia.services.CinemaService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Contrôleur chargé de gérer les interactions utilisateur
 * relatives à la gestion des films.
 *
 * @see FilmService
 * @see CinemaService
 */
@Controller
@RequestMapping("/films")
@RequiredArgsConstructor
public class FilmController {

    private final FilmService filmService;
    private final CinemaService cinemaService;

    /**
     * Affiche tous les films ou uniquement les films
     * programmés dans un cinéma donné.
     *
     * @param cinemaId identifiant facultatif du cinéma
     * @param model modèle contenant les données de la vue
     * @param redirectAttributes attributs transmis après redirection
     * @return vue affichant la liste des films
     *         ou redirection en cas d'erreur
     */
    @GetMapping
    public String getAllFilms(
            @RequestParam(name = "cinemaId", required = false) Long cinemaId,
            Model model,
            RedirectAttributes redirectAttributes) {

        List<Film> films;

        try {
            if (cinemaId != null) {
                Cinema cinema = cinemaService.getCinemaById(cinemaId);

                films = filmService.getFilmsByCinemaId(cinemaId);

                model.addAttribute("cinema", cinema);
            } else {
                films = filmService.getAllFilms();
            }

            model.addAttribute("films", films);

            return "films/list";

        } catch (EntityNotFoundException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());

            return "redirect:/films";
        }
    }

    /**
     * Affiche le formulaire d'ajout d'un film.
     *
     * @param model modèle contenant les données de la vue
     * @return formulaire de gestion d'un film
     */
    @GetMapping("/add")
    public String addFilm(Model model) {
        model.addAttribute("film", new Film());

        return "films/form";
    }

    /**
     * Affiche le formulaire de modification d'un film.
     *
     * @param id identifiant du film à modifier
     * @param model modèle contenant les données de la vue
     * @param redirectAttributes attributs transmis après redirection
     * @return formulaire de modification ou redirection en cas d'erreur
     */
    @GetMapping("/edit/{id}")
    public String editFilm(@PathVariable("id") Long id,
                           Model model,
                           RedirectAttributes redirectAttributes) {

        try {
            model.addAttribute("film", filmService.getFilmById(id));

            return "films/form";

        } catch (EntityNotFoundException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());

            return "redirect:/films";
        }
    }

    /**
     * Enregistre un nouveau film ou modifie un film existant.
     *
     * @param film film issu du formulaire
     * @param bindingResult résultat de la validation
     * @param redirectAttributes attributs transmis après redirection
     * @return redirection vers la liste ou formulaire en cas d'erreur
     */
    @PostMapping("/save")
    public String saveFilm(@Valid @ModelAttribute("film") Film film,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            return "films/form";
        }

        try {
            filmService.saveFilm(film);

            redirectAttributes.addFlashAttribute(
                    "success", "Le film a été enregistré avec succès");

        } catch (EntityNotFoundException e) {
            bindingResult.reject("film.notFound", e.getMessage());

            return "films/form";
        }

        return "redirect:/films";
    }

    /**
     * Supprime un film à partir de son identifiant.
     *
     * @param id identifiant du film à supprimer
     * @param redirectAttributes attributs transmis après redirection
     * @return redirection vers la liste des films
     */
    @PostMapping("/delete/{id}")
    public String deleteFilm(@PathVariable("id") Long id,
                             RedirectAttributes redirectAttributes) {

        try {
            filmService.deleteFilm(id);

            redirectAttributes.addFlashAttribute(
                    "success", "Le film a été supprimé avec succès");

        } catch (EntityNotFoundException | IllegalStateException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/films";
    }
}