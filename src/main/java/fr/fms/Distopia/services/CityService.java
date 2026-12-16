package fr.fms.Distopia.services;

import fr.fms.Distopia.entities.City;

import java.util.List;

/**
 * Définit les opérations métier relatives à la gestion des villes
 */
public interface CityService {

    /**
     * Récupère toutes les villes enregistrées.
     *
     * @return listes des villes.
     */
    List<City> getAllCities();

    /**
     * Récupère une ville à partir de son identifiant
     *
     * @param id identifiant de la ville.
     * @return ville correspondante à l'identifiant.
     */
    City getCityById(Long id);

    /**
     * Enregistre une nouvelle ville, ou modifie une ville existante.
     *
     * @param city ville à enregistrer.
     * @return ville enregistrée.
     */
    City saveCity(City city);

    /**
     * Supprime une ville à partir de son identifiant
     *
     * @param id identifiant de la ville
     */
    void deleteCity(Long id);
}
