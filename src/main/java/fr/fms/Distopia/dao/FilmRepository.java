package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FilmRepository extends JpaRepository<Film, Long> {

    @Query("SELECT DISTINCT cs.film FROM CinemaScreening cs WHERE cs.cinema.id = :cinemaId")
    List<Film> findByCinemaId(@Param("cinemaId") Long cinemaId);
}
