package fr.fms.Distopia.services;

import fr.fms.Distopia.entities.Cinema;

import java.util.List;

/**
 * Définit les opérations métier relatives à la gestion des cinémas.
 */
public interface CinemaService {

    /**
     * Récupère tous les cinémas enregistrés.
     *
     * @return liste des cinémas.
     */
    List<Cinema> getAllCinemas();

    /**
     * Récupère un cinéma à partir de son identifiant.
     *
     * @param id identifiant du cinéma.
     */
    Cinema getCinemaById(Long id);

    /**
     * Enregistre un nouveau cinéma ou modifie un cinéma existant.
     *
     * @param cinema cinéma à enregistrer.
     * @return cinéma enregistré.
     */
    Cinema saveCinema(Cinema cinema);

    /**
     * Supprime un cinéma à partir de son identifiant.
     *
     * @param id identifiant du cinéma.
     */
    void deleteCinema(Long id);

    /**
     * Récupère tous les cinémas associés à une ville.
     *
     * @param cityId identifiant de la ville.
     * @return liste des cinémas de la ville.
     */
    List<Cinema> getCinemasByCityId(Long cityId);

    /**
     * Recherche les cinémas dont le nom contient le mot-clé fourni,
     * sans distinction entre majuscules et minuscules.
     *
     * @param keyword mot-clé recherché.
     * @return liste des cinémas correspondant à la recherche.
     */
    List<Cinema> searchCinemas(String keyword);
}