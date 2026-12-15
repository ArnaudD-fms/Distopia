package fr.fms.Distopia.services.impl;

import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.entities.City;
import fr.fms.Distopia.dao.CinemaRepository;
import fr.fms.Distopia.dao.CinemaScreeningRepository;
import fr.fms.Distopia.services.CinemaService;
import fr.fms.Distopia.services.CityService;
import jakarta.persistence.EntityNotFoundException;
import lombok.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implémentation du service de gestion des cinémas.
 *
 * @see CinemaService
 */
@Service
@RequiredArgsConstructor
@Transactional
public class CinemaServiceImpl implements CinemaService {

    private final CinemaRepository cinemaRepository;
    private final CinemaScreeningRepository cinemaScreeningRepository;
    private final CityService cityService;

    @Override
    public List<Cinema> getAllCinemas() {
        return cinemaRepository.findAll();
    }

    @Override
    public Cinema getCinemaById(Long id) {
        return cinemaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cinéma introuvable : " + id));
    }

    @Override
    public Cinema saveCinema(Cinema cinema) {
        return cinemaRepository.save(cinema);
    }

    @Override
    public void deleteCinema(Long id) {
        Cinema cinema = getCinemaById(id);

        if (!cinemaScreeningRepository
                .findByCinemaId(id).isEmpty()) {
            throw new IllegalStateException(
                    "Impossible de supprimer un cinéma possédant des séances");
        }

        cinemaRepository.delete(cinema);
    }

    @Override
    public List<Cinema> getCinemasByCityId(Long cityId) {
        return cinemaRepository.findByCityId(cityId);
    }

    @Override
    public List<Cinema> searchCinemas(String keyword) {
        return cinemaRepository.findByNameContainingIgnoreCase(keyword);
    }
}