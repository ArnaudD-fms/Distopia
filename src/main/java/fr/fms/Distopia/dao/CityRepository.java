package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.City;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interface de persistance des entités {@link City}.
 *
 * <p>
 * Fournit les opérations CRUD
 * </p>
 */
public interface CityRepository extends JpaRepository<City, Long> {
}
