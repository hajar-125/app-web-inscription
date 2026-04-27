package ma.ensam.inscription.repository;

import ma.ensam.inscription.entity.Inscription;
import ma.ensam.inscription.entity.Inscription.StatutInscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InscriptionRepository extends JpaRepository<Inscription, Long> {

    List<Inscription> findByEtudiantId(Long etudiantId);

    List<Inscription> findByFormationId(Long formationId);

    List<Inscription> findByStatut(StatutInscription statut);

    Optional<Inscription> findByNumeroDossier(String numeroDossier);

    // Vérifier si un étudiant est déjà inscrit à une formation
    boolean existsByEtudiantIdAndFormationId(Long etudiantId, Long formationId);

    // Compter les inscriptions validées pour une formation
    @Query("SELECT COUNT(i) FROM Inscription i WHERE i.formation.id = :formationId AND i.statut = 'VALIDEE'")
    long countValidatedByFormation(@Param("formationId") Long formationId);

    // Stats globales
    @Query("SELECT i.statut, COUNT(i) FROM Inscription i GROUP BY i.statut")
    List<Object[]> countByStatut();
}
