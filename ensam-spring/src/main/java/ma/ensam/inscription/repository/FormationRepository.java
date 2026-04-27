package ma.ensam.inscription.repository;

import ma.ensam.inscription.entity.Formation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FormationRepository extends JpaRepository<Formation, Long> {

    // Recherche par catégorie
    List<Formation> findByCategorie(String categorie);

    // Recherche par mode
    List<Formation> findByMode(Formation.ModeFormation mode);

    // Formations actives uniquement
    List<Formation> findByActiveTrue();

    // Recherche par mot-clé dans le titre ou la description
    @Query("SELECT f FROM Formation f WHERE " +
           "LOWER(f.titre) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(f.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Formation> searchByKeyword(@Param("keyword") String keyword);

    // Formations avec des places disponibles
    @Query("SELECT f FROM Formation f WHERE f.placesDisponibles > " +
           "(SELECT COUNT(i) FROM Inscription i WHERE i.formation = f AND i.statut = 'VALIDEE')")
    List<Formation> findFormationsWithAvailablePlaces();
}
