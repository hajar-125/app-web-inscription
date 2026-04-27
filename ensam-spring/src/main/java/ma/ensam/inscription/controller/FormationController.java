package ma.ensam.inscription.controller;

import jakarta.validation.Valid;
import ma.ensam.inscription.dto.FormationDTO;
import ma.ensam.inscription.entity.Formation;
import ma.ensam.inscription.service.FormationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/formations")
@CrossOrigin(origins = "*")
public class FormationController {

    private final FormationService formationService;

    public FormationController(FormationService formationService) {
        this.formationService = formationService;
    }

    @GetMapping
    public ResponseEntity<List<Formation>> getAll(
            @RequestParam(required = false) String categorie,
            @RequestParam(required = false) String search) {
        if (search != null && !search.isBlank())
            return ResponseEntity.ok(formationService.search(search));
        if (categorie != null && !categorie.isBlank())
            return ResponseEntity.ok(formationService.findByCategorie(categorie));
        return ResponseEntity.ok(formationService.findAll());
    }

    @GetMapping("/actives")
    public ResponseEntity<List<Formation>> getActives() {
        return ResponseEntity.ok(formationService.findActive());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Formation> getById(@PathVariable Long id) {
        return ResponseEntity.ok(formationService.findById(id));
    }

    @GetMapping("/{id}/places")
    public ResponseEntity<Integer> getPlacesRestantes(@PathVariable Long id) {
        return ResponseEntity.ok(formationService.getPlacesRestantes(id));
    }

    @PostMapping
    public ResponseEntity<Formation> create(@Valid @RequestBody FormationDTO.Request dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(formationService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Formation> update(@PathVariable Long id,
                                            @Valid @RequestBody FormationDTO.Request dto) {
        return ResponseEntity.ok(formationService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        formationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
