package fr.fms.Distopia.controllers;

import fr.fms.Distopia.entities.Film;
import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.services.FilmService;
import fr.fms.Distopia.services.CinemaService;
import jakarta.persistence.EntityNotFoundException;
import lombok.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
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
}