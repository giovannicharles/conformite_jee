package com.nextcommunity.nextlearn.controller;

import com.nextcommunity.nextlearn.entity.Utilisateur;
import com.nextcommunity.nextlearn.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class UtilisateurController {

    private final UtilisateurRepository utilisateurRepo;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    public List<Utilisateur> getAll() {
        List<Utilisateur> users = utilisateurRepo.findAll();
        users.forEach(u -> u.setMotDePasse(""));
        return users;
    }

    @PostMapping
    public ResponseEntity<Utilisateur> create(@RequestBody Utilisateur user) {
        user.setMotDePasse(passwordEncoder.encode(user.getMotDePasse()));
        return ResponseEntity.ok(utilisateurRepo.save(user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Utilisateur> update(@PathVariable Long id, @RequestBody Utilisateur user) {
        Utilisateur existing = utilisateurRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
        existing.setNom(user.getNom());
        existing.setEmail(user.getEmail());
        existing.setRole(user.getRole());
        if (user.getMotDePasse() != null && !user.getMotDePasse().isBlank()) {
            existing.setMotDePasse(passwordEncoder.encode(user.getMotDePasse()));
        }
        return ResponseEntity.ok(utilisateurRepo.save(existing));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        utilisateurRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}