package fr.fms.Distopia.services.impl;

import fr.fms.Distopia.dao.CityRepository;
import fr.fms.Distopia.entities.Cinema;
import fr.fms.Distopia.dao.CinemaRepository;
import fr.fms.Distopia.dao.CinemaScreeningRepository;
import fr.fms.Distopia.services.CinemaService;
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
    private final CityRepository cityRepository;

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
        if (cinema.getCity() == null || cinema.getCity().getId() == null) {
            throw new IllegalArgumentException("La ville est obligatoire");
        }

        if (!cityRepository.existsById(cinema.getCity().getId())) {
            throw new EntityNotFoundException("Ville introuvable");
        }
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