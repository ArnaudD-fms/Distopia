package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.CinemaScreening;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interface de persistance des entités {@link CinemaScreening}.
 *
 * <p>
 * Fournit les opérations CRUD
 * </p>
 */
public interface CinemaScreeningRepository extends JpaRepository<CinemaScreening, Long> {
}
