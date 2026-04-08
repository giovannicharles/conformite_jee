package com.nextcommunity.nextlearn.controller;

import com.nextcommunity.nextlearn.entity.ProfilRequis;
import com.nextcommunity.nextlearn.repository.ProfilRequisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profil-requis")
@RequiredArgsConstructor
@PreAuthorize("hasRole('CHEF_SERVICE')")
public class ProfilRequisController {

    private final ProfilRequisRepository profilRequisRepo;

    @GetMapping("/poste/{posteId}")
    public List<ProfilRequis> getByPoste(@PathVariable Long posteId) {
        return profilRequisRepo.findByPosteId(posteId);
    }

    @PostMapping
    public ResponseEntity<ProfilRequis> create(@RequestBody ProfilRequis profilRequis) {
        return ResponseEntity.ok(profilRequisRepo.save(profilRequis));
    }

    @PutMapping
    public ResponseEntity<ProfilRequis> update(@RequestBody ProfilRequis profilRequis) {
        return ResponseEntity.ok(profilRequisRepo.save(profilRequis));
    }

    @DeleteMapping("/poste/{posteId}/competence/{competenceId}")
    @Transactional
    public ResponseEntity<Void> delete(@PathVariable Long posteId, @PathVariable Long competenceId) {
        profilRequisRepo.deleteByPosteIdAndCompetenceId(posteId, competenceId);
        return ResponseEntity.noContent().build();
    }
}
