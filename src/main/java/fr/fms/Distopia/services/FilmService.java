package fr.fms.Distopia.services;

import fr.fms.Distopia.entities.Film;

import java.util.List;

/**
 * Définit les opérations métier relatives à la gestion des films.
 */
public interface FilmService {

    /**
     * Récupère tous les films enregistrés.
     *
     * @return liste des films.
     */
    List<Film> getAllFilms();

    /**
     * Récupère un film à partir de son identifiant.
     *
     * @param id identifiant du film.
     * @return film correspondant à l'identifiant.
     */
    Film getFilmById(Long id);

    /**
     * Enregistre un nouveau film ou modifie un film existant.
     *
     * @param film film à enregistrer.
     * @return film enregistré.
     */
    Film saveFilm(Film film);

    /**
     * Supprime un film à partir de son identifiant.
     *
     * @param id identifiant du film.
     */
    void deleteFilm(Long id);

    /**
     * Récupère tous les films programmés dans un cinéma,
     * sans doublons.
     *
     * @param cinemaId identifiant du cinéma
     * @return liste des films programmés dans le cinéma
     */
    List<Film> getFilmsByCinemaId(Long cinemaId);
}