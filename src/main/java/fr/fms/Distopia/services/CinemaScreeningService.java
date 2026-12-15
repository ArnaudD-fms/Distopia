package fr.fms.Distopia.services;

import fr.fms.Distopia.entities.CinemaScreening;

import java.util.List;

/**
 * Définit les opérations métier relatives à la gestion
 * des séances de cinéma.
 */
public interface CinemaScreeningService {

    /**
     * Récupère toutes les séances enregistrées.
     *
     * @return liste des séances.
     */
    List<CinemaScreening> getAllScreenings();

    /**
     * Récupère une séance à partir de son identifiant.
     *
     * @param id identifiant de la séance.
     * @return séance correspondant à l'identifiant.
     */
    CinemaScreening getScreeningById(Long id);

    /**
     * Enregistre une nouvelle séance ou modifie une séance existante.
     *
     * @param screening séance à enregistrer.
     * @return séance enregistrée.
     */
    CinemaScreening saveScreening(CinemaScreening screening);

    /**
     * Supprime une séance à partir de son identifiant.
     *
     * @param id identifiant de la séance.
     */
    void deleteScreening(Long id);

    /**
     * Récupère toutes les séances d'un film.
     *
     * @param filmId identifiant du film.
     * @return liste des séances du film.
     */
    List<CinemaScreening> getScreeningsByFilmId(Long filmId);

    /**
     * Récupère toutes les séances d'un cinéma.
     *
     * @param cinemaId identifiant du cinéma.
     * @return liste des séances du cinéma.
     */
    List<CinemaScreening> getScreeningsByCinemaId(Long cinemaId);

    /**
     * Récupère les séances d'un film dans un cinéma donné,
     *
     * @param cinemaId identifiant du cinéma.
     * @param filmId identifiant du film.
     * @return liste des séances correspondant aux critères.
     */
    List<CinemaScreening> getScreeningsByCinemaIdAndFilmId(
            Long cinemaId, Long filmId);
}