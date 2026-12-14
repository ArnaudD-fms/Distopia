package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.Film;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FilmRepository extends JpaRepository<Film, Long> {
}
