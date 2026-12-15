package fr.fms.Distopia.services.impl;

import fr.fms.Distopia.entities.CinemaScreening;
import fr.fms.Distopia.dao.CinemaScreeningRepository;
import fr.fms.Distopia.services.CinemaScreeningService;
import jakarta.persistence.EntityNotFoundException;
import lombok.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implémentation du service de gestion des séances de cinéma.
 *
 * @see CinemaScreeningService
 */
@Service
@RequiredArgsConstructor
@Transactional
public class CinemaScreeningServiceImpl implements CinemaScreeningService {

    private final CinemaScreeningRepository cinemaScreeningRepository;

    @Override
    public List<CinemaScreening> getAllScreenings() {
        return cinemaScreeningRepository.findAll();
    }

    @Override
    public CinemaScreening getScreeningById(Long id) {
        return cinemaScreeningRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Séance introuvable : " + id));
    }

    @Override
    public CinemaScreening saveScreening(CinemaScreening screening) {
        return cinemaScreeningRepository.save(screening);
    }

    @Override
    public void deleteScreening(Long id) {
        CinemaScreening screening = getScreeningById(id);

        cinemaScreeningRepository.delete(screening);
    }

    @Override
    public List<CinemaScreening> getScreeningsByFilmId(Long filmId) {
        return cinemaScreeningRepository
                .findByFilmId(filmId);
    }

    @Override
    public List<CinemaScreening> getScreeningsByCinemaId(Long cinemaId) {
        return cinemaScreeningRepository
                .findByCinemaId(cinemaId);
    }

    @Override
    public List<CinemaScreening> getScreeningsByCinemaIdAndFilmId(
            Long cinemaId, Long filmId) {
        return cinemaScreeningRepository
                .findByCinemaIdAndFilmId(cinemaId, filmId);
    }
}