package com.nextcommunity.nextlearn.controller;

import com.nextcommunity.nextlearn.entity.Competence;
import com.nextcommunity.nextlearn.repository.CompetenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/competences")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','CHEF_SERVICE','RH')")
public class CompetenceController {

    private final CompetenceRepository competenceRepo;

    @GetMapping
    public List<Competence> getAll() {
        return competenceRepo.findAll();
    }

    @PostMapping
    public ResponseEntity<Competence> create(@RequestBody Competence competence) {
        return ResponseEntity.ok(competenceRepo.save(competence));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Competence> update(@PathVariable Long id, @RequestBody Competence competence) {
        Competence existing = competenceRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Compétence introuvable"));
        existing.setNom(competence.getNom());
        existing.setCategorie(competence.getCategorie());
        return ResponseEntity.ok(competenceRepo.save(existing));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        competenceRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
