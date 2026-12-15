package fr.fms.Distopia.dao;

import fr.fms.Distopia.entities.Cinema;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Interface de persistance des entités {@link Cinema}.
 *
 * <p>
 * Fournit les opérations CRUD ainsi que les méthodes de
 * recherche des cinémas par ville et par mot-clé.
 * </p>
 */
public interface CinemaRepository extends JpaRepository<Cinema, Long> {

    /**
     * Récupère tous les cinémas associés à une ville.
     *
     * @param cityId identifiant de la ville.
     * @return liste des cinémas associés à la ville,
     *         ou une liste vide si aucun cinéma n'est trouvé.
     */
    List<Cinema> findByCityId(Long cityId);

    /**
     * Recherche les cinémas dont le nom contient le mot-clé
     * fourni, sans distinction entre majuscules et minuscules.
     *
     * @param keyword mot-clé recherché.
     * @return liste des cinémas correspondant à la recherche,
     *         ou une liste vide si aucun cinéma n'est trouvé.
     */
    List<Cinema> findByNameContainingIgnoreCase(String keyword);

}
