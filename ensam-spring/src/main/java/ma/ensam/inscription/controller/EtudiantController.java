package ma.ensam.inscription.controller;

import jakarta.validation.Valid;
import ma.ensam.inscription.entity.Etudiant;
import ma.ensam.inscription.entity.Inscription;
import ma.ensam.inscription.service.EtudiantService;
import ma.ensam.inscription.service.InscriptionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
@CrossOrigin(origins = "*")
public class EtudiantController {

    private final EtudiantService etudiantService;
    private final InscriptionService inscriptionService;

    public EtudiantController(EtudiantService etudiantService, InscriptionService inscriptionService) {
        this.etudiantService     = etudiantService;
        this.inscriptionService  = inscriptionService;
    }

    @GetMapping
    public ResponseEntity<List<Etudiant>> getAll() {
        return ResponseEntity.ok(etudiantService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> getById(@PathVariable Long id) {
        return ResponseEntity.ok(etudiantService.findById(id));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<Etudiant> getByEmail(@PathVariable String email) {
        return ResponseEntity.ok(etudiantService.findByEmail(email));
    }

    @GetMapping("/{id}/inscriptions")
    public ResponseEntity<List<Inscription>> getInscriptions(@PathVariable Long id) {
        return ResponseEntity.ok(inscriptionService.findByEtudiant(id));
    }

    @PostMapping
    public ResponseEntity<Etudiant> create(@Valid @RequestBody Etudiant etudiant) {
        return ResponseEntity.status(HttpStatus.CREATED).body(etudiantService.create(etudiant));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Etudiant> update(@PathVariable Long id, @Valid @RequestBody Etudiant etudiant) {
        return ResponseEntity.ok(etudiantService.update(id, etudiant));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        etudiantService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
