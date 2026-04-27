package ma.ensam.inscription.service;

import ma.ensam.inscription.entity.Etudiant;
import ma.ensam.inscription.entity.Formation;
import ma.ensam.inscription.entity.Inscription;
import ma.ensam.inscription.entity.Inscription.StatutInscription;
import ma.ensam.inscription.repository.InscriptionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class InscriptionService {

    private static final Logger log = LoggerFactory.getLogger(InscriptionService.class);

    private final InscriptionRepository inscriptionRepository;
    private final EtudiantService etudiantService;
    private final FormationService formationService;

    public InscriptionService(InscriptionRepository inscriptionRepository,
                               EtudiantService etudiantService,
                               FormationService formationService) {
        this.inscriptionRepository = inscriptionRepository;
        this.etudiantService = etudiantService;
        this.formationService = formationService;
    }

    public Inscription inscrire(Long etudiantId, Long formationId, String motivation) {
        Etudiant etudiant   = etudiantService.findById(etudiantId);
        Formation formation = formationService.findById(formationId);

        if (inscriptionRepository.existsByEtudiantIdAndFormationId(etudiantId, formationId)) {
            throw new RuntimeException("Cet étudiant est déjà inscrit à cette formation.");
        }

        int placesRestantes = formationService.getPlacesRestantes(formationId);
        if (placesRestantes <= 0) {
            throw new RuntimeException("Plus de places disponibles pour cette formation.");
        }

        Inscription inscription = Inscription.builder()
            .etudiant(etudiant)
            .formation(formation)
            .motivation(motivation)
            .statut(StatutInscription.EN_ATTENTE)
            .build();

        Inscription saved = inscriptionRepository.save(inscription);
        log.info("Nouvelle inscription: {} - {}", saved.getNumeroDossier(), formation.getTitre());
        return saved;
    }

    @Transactional(readOnly = true)
    public List<Inscription> findAll() {
        return inscriptionRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Inscription> findByEtudiant(Long etudiantId) {
        return inscriptionRepository.findByEtudiantId(etudiantId);
    }

    @Transactional(readOnly = true)
    public List<Inscription> findByFormation(Long formationId) {
        return inscriptionRepository.findByFormationId(formationId);
    }

    @Transactional(readOnly = true)
    public Inscription findById(Long id) {
        return inscriptionRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Inscription non trouvée: " + id));
    }

    @Transactional(readOnly = true)
    public Inscription findByDossier(String numeroDossier) {
        return inscriptionRepository.findByNumeroDossier(numeroDossier)
            .orElseThrow(() -> new RuntimeException("Dossier non trouvé: " + numeroDossier));
    }

    public Inscription changerStatut(Long id, StatutInscription nouveauStatut) {
        Inscription inscription = findById(id);
        inscription.setStatut(nouveauStatut);
        log.info("Statut mis à jour: {} → {}", inscription.getNumeroDossier(), nouveauStatut);
        return inscriptionRepository.save(inscription);
    }

    public Inscription valider(Long id) { return changerStatut(id, StatutInscription.VALIDEE); }
    public Inscription refuser(Long id) { return changerStatut(id, StatutInscription.REFUSEE); }

    public void supprimer(Long id) { inscriptionRepository.deleteById(id); }

    @Transactional(readOnly = true)
    public Map<String, Long> getStats() {
        List<Object[]> raw = inscriptionRepository.countByStatut();
        Map<String, Long> stats = new LinkedHashMap<>();
        stats.put("EN_ATTENTE", 0L);
        stats.put("VALIDEE",    0L);
        stats.put("REFUSEE",    0L);
        for (Object[] row : raw) {
            stats.put(row[0].toString(), (Long) row[1]);
        }
        stats.put("TOTAL", (long) inscriptionRepository.count());
        return stats;
    }
}
