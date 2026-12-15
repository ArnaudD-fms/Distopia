package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.CinemaScreening;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Interface de persistance des entités {@link CinemaScreening}.
 *
 * <p>
 * Fournit les opérations CRUD
 * </p>
 */
public interface CinemaScreeningRepository extends JpaRepository<CinemaScreening, Long> {

    List<CinemaScreening> findByFilmId(Long filmId);

    List<CinemaScreening> findByCinemaId(Long cinemaId);

    List<CinemaScreening> findByCinemaIdAndFilmId(Long cinemaId, Long filmId);
}
