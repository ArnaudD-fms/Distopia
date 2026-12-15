package fr.fms.Distopia.services.impl;

import fr.fms.Distopia.dao.CinemaRepository;
import fr.fms.Distopia.dao.CityRepository;
import fr.fms.Distopia.entities.City;
import fr.fms.Distopia.services.CinemaService;
import fr.fms.Distopia.services.CityService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implémentation du service de gestion des villes.
 *
 * @see CityService
 */
@Service
@RequiredArgsConstructor
@Transactional
public class CityServiceImpl implements CityService {

    private final CityRepository cityRepository;
    private final CinemaRepository cinemaRepository;

    @Override
    public List<City> gatAllCites() {
        return cityRepository.findAll();
    }

    @Override
    public City getCityById(Long id) {
        return cityRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Ville introuvable : " + id));
    }

    @Override
    public City saveCity(City city) {
        return cityRepository.save(city);
    }

    @Override
    public void deleteCity(Long id) {
        City city = getCityById(id);

        if (!cinemaRepository.findByCityId(id).isEmpty()) {
            throw new IllegalStateException(
                    "Impossible de supprimer une ville possédant des cinémas");
        }

        cityRepository.delete(city);
    }
}
