package ma.ensam.inscription.repository;

import ma.ensam.inscription.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    Optional<Etudiant> findByEmail(String email);

    Optional<Etudiant> findByCin(String cin);

    boolean existsByEmail(String email);

    boolean existsByCin(String cin);
}
