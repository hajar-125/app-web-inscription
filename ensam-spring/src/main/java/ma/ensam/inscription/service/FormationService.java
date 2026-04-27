package ma.ensam.inscription.service;

import ma.ensam.inscription.dto.FormationDTO;
import ma.ensam.inscription.entity.Formation;
import ma.ensam.inscription.repository.FormationRepository;
import ma.ensam.inscription.repository.InscriptionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class FormationService {

    private static final Logger log = LoggerFactory.getLogger(FormationService.class);

    private final FormationRepository formationRepository;
    private final InscriptionRepository inscriptionRepository;

    public FormationService(FormationRepository formationRepository,
                            InscriptionRepository inscriptionRepository) {
        this.formationRepository = formationRepository;
        this.inscriptionRepository = inscriptionRepository;
    }

    public Formation create(FormationDTO.Request dto) {
        log.debug("Création formation: {}", dto.getTitre());
        Formation formation = Formation.builder()
            .titre(dto.getTitre())
            .categorie(dto.getCategorie())
            .description(dto.getDescription())
            .duree(dto.getDuree())
            .placesDisponibles(dto.getPlacesDisponibles())
            .session(dto.getSession())
            .mode(dto.getMode() != null ? dto.getMode() : Formation.ModeFormation.PRESENTIEL)
            .active(true)
            .build();
        return formationRepository.save(formation);
    }

    @Transactional(readOnly = true)
    public List<Formation> findAll() {
        return formationRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Formation> findActive() {
        return formationRepository.findByActiveTrue();
    }

    @Transactional(readOnly = true)
    public Formation findById(Long id) {
        return formationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Formation non trouvée: " + id));
    }

    @Transactional(readOnly = true)
    public List<Formation> findByCategorie(String categorie) {
        return formationRepository.findByCategorie(categorie);
    }

    @Transactional(readOnly = true)
    public List<Formation> search(String keyword) {
        return formationRepository.searchByKeyword(keyword);
    }

    public Formation update(Long id, FormationDTO.Request dto) {
        Formation formation = findById(id);
        formation.setTitre(dto.getTitre());
        formation.setCategorie(dto.getCategorie());
        formation.setDescription(dto.getDescription());
        formation.setDuree(dto.getDuree());
        formation.setPlacesDisponibles(dto.getPlacesDisponibles());
        formation.setSession(dto.getSession());
        if (dto.getMode() != null) formation.setMode(dto.getMode());
        return formationRepository.save(formation);
    }

    public void delete(Long id) {
        Formation formation = findById(id);
        formation.setActive(false);
        formationRepository.save(formation);
    }

    @Transactional(readOnly = true)
    public int getPlacesRestantes(Long formationId) {
        Formation f = findById(formationId);
        long validees = inscriptionRepository.countValidatedByFormation(formationId);
        return (int)(f.getPlacesDisponibles() - validees);
    }
}
