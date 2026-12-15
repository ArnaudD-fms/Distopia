package fr.fms.Distopia.services.impl;

import fr.fms.Distopia.entities.Film;
import fr.fms.Distopia.dao.FilmRepository;
import fr.fms.Distopia.dao.CinemaScreeningRepository;
import fr.fms.Distopia.services.FilmService;
import jakarta.persistence.EntityNotFoundException;
import lombok.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implémentation du service de gestion des films.
 *
 * @see FilmService
 */
@Service
@RequiredArgsConstructor
@Transactional
public class FilmServiceImpl implements FilmService {

    private final FilmRepository filmRepository;
    private final CinemaScreeningRepository cinemaScreeningRepository;

    @Override
    public List<Film> getAllFilms() {
        return filmRepository.findAll();
    }

    @Override
    public Film getFilmById(Long id) {
        return filmRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Film introuvable : " + id));
    }

    @Override
    public Film saveFilm(Film film) {
        return filmRepository.save(film);
    }

    @Override
    public void deleteFilm(Long id) {
        Film film = getFilmById(id);

        if (!cinemaScreeningRepository
                .findByFilmId(id).isEmpty()) {
            throw new IllegalStateException(
                    "Impossible de supprimer un film possédant des séances");
        }

        filmRepository.delete(film);
    }

    @Override
    public List<Film> getFilmsByCinemaId(Long cinemaId) {
        return filmRepository.findByCinemaId(cinemaId);
    }
}