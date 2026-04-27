package ma.ensam.inscription.controller;

import ma.ensam.inscription.entity.Inscription;
import ma.ensam.inscription.entity.Inscription.StatutInscription;
import ma.ensam.inscription.service.InscriptionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inscriptions")
@CrossOrigin(origins = "*")
public class InscriptionController {

    private final InscriptionService inscriptionService;

    public InscriptionController(InscriptionService inscriptionService) {
        this.inscriptionService = inscriptionService;
    }

    record InscriptionRequest(Long etudiantId, Long formationId, String motivation) {}

    @GetMapping
    public ResponseEntity<List<Inscription>> getAll() {
        return ResponseEntity.ok(inscriptionService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Inscription> getById(@PathVariable Long id) {
        return ResponseEntity.ok(inscriptionService.findById(id));
    }

    @GetMapping("/dossier/{numero}")
    public ResponseEntity<Inscription> getByDossier(@PathVariable String numero) {
        return ResponseEntity.ok(inscriptionService.findByDossier(numero));
    }

    @GetMapping("/formation/{formationId}")
    public ResponseEntity<List<Inscription>> getByFormation(@PathVariable Long formationId) {
        return ResponseEntity.ok(inscriptionService.findByFormation(formationId));
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getStats() {
        return ResponseEntity.ok(inscriptionService.getStats());
    }

    @PostMapping
    public ResponseEntity<Inscription> inscrire(@RequestBody InscriptionRequest req) {
        Inscription inscription = inscriptionService.inscrire(
            req.etudiantId(), req.formationId(), req.motivation());
        return ResponseEntity.status(HttpStatus.CREATED).body(inscription);
    }

    @PatchMapping("/{id}/valider")
    public ResponseEntity<Inscription> valider(@PathVariable Long id) {
        return ResponseEntity.ok(inscriptionService.valider(id));
    }

    @PatchMapping("/{id}/refuser")
    public ResponseEntity<Inscription> refuser(@PathVariable Long id) {
        return ResponseEntity.ok(inscriptionService.refuser(id));
    }

    @PatchMapping("/{id}/statut")
    public ResponseEntity<Inscription> changerStatut(@PathVariable Long id,
                                                     @RequestParam StatutInscription statut) {
        return ResponseEntity.ok(inscriptionService.changerStatut(id, statut));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        inscriptionService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
