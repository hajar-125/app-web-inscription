package ma.ensam.inscription.service;

import ma.ensam.inscription.entity.Etudiant;
import ma.ensam.inscription.repository.EtudiantRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EtudiantService {

    private static final Logger log = LoggerFactory.getLogger(EtudiantService.class);

    private final EtudiantRepository etudiantRepository;

    public EtudiantService(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
    }

    public Etudiant create(Etudiant etudiant) {
        if (etudiantRepository.existsByEmail(etudiant.getEmail())) {
            throw new RuntimeException("Email déjà utilisé: " + etudiant.getEmail());
        }
        if (etudiantRepository.existsByCin(etudiant.getCin())) {
            throw new RuntimeException("CIN déjà utilisé: " + etudiant.getCin());
        }
        log.debug("Création étudiant: {} {}", etudiant.getPrenom(), etudiant.getNom());
        return etudiantRepository.save(etudiant);
    }

    @Transactional(readOnly = true)
    public List<Etudiant> findAll() {
        return etudiantRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Etudiant findById(Long id) {
        return etudiantRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Étudiant non trouvé: " + id));
    }

    @Transactional(readOnly = true)
    public Etudiant findByEmail(String email) {
        return etudiantRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Étudiant non trouvé: " + email));
    }

    public Etudiant update(Long id, Etudiant updated) {
        Etudiant existing = findById(id);
        existing.setPrenom(updated.getPrenom());
        existing.setNom(updated.getNom());
        existing.setTelephone(updated.getTelephone());
        existing.setAdresse(updated.getAdresse());
        existing.setNiveauEtudes(updated.getNiveauEtudes());
        existing.setDateNaissance(updated.getDateNaissance());
        return etudiantRepository.save(existing);
    }

    public void delete(Long id) {
        etudiantRepository.deleteById(id);
    }
}
