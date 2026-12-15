package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.City;
import fr.fms.Distopia.entities.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Interface de persistance des entités {@link Film}.
 *
 * <p>
 * Fournit les opérations CRUD ainsi qu'une méthode de recherche de tous les films
 * difusés dans un cinéma.
 * </p>
 */
public interface FilmRepository extends JpaRepository<Film, Long> {

    /**
     * Récupère tous les films associés à un cinéma
     *
     * @param cinemaId identifiant du cinéma.
     * @return liste des films associés au cinéma,
     *          ou une liste vide si aucun film n'est trouvé.
     */
    @Query("SELECT DISTINCT cs.film FROM CinemaScreening cs WHERE cs.cinema.id = :cinemaId")
    List<Film> findByCinemaId(@Param("cinemaId") Long cinemaId);
}
