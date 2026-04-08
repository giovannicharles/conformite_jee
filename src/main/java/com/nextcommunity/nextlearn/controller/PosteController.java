package com.nextcommunity.nextlearn.controller;

import com.nextcommunity.nextlearn.entity.Poste;
import com.nextcommunity.nextlearn.repository.PosteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/postes")
@RequiredArgsConstructor
public class PosteController {

    private final PosteRepository posteRepo;

    @GetMapping("/service/{serviceId}")
    @PreAuthorize("hasRole('CHEF_SERVICE')")
    public List<Poste> getByService(@PathVariable Long serviceId) {
        return posteRepo.findByServiceId(serviceId);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','CHEF_SERVICE','RH')")
    public List<Poste> getAll() {
        return posteRepo.findAll();
    }

    @PostMapping
    @PreAuthorize("hasRole('CHEF_SERVICE')")
    public ResponseEntity<Poste> create(@RequestBody Poste poste) {
        return ResponseEntity.ok(posteRepo.save(poste));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('CHEF_SERVICE')")
    public ResponseEntity<Poste> update(@PathVariable Long id, @RequestBody Poste poste) {
        Poste existing = posteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Poste introuvable"));
        existing.setTitre(poste.getTitre());
        existing.setDescription(poste.getDescription());
        return ResponseEntity.ok(posteRepo.save(existing));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('CHEF_SERVICE')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        posteRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
