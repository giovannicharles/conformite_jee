package com.nextcommunity.nextlearn.controller;

import com.nextcommunity.nextlearn.dto.TestDtos;
import com.nextcommunity.nextlearn.entity.Employe;
import com.nextcommunity.nextlearn.entity.Utilisateur;
import com.nextcommunity.nextlearn.repository.EmployeRepository;
import com.nextcommunity.nextlearn.repository.ServiceRepository;
import com.nextcommunity.nextlearn.services.EvaluationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evaluations")
@RequiredArgsConstructor
public class EvaluationController {

    private final EvaluationService evaluationService;
    private final EmployeRepository employeRepo;
    private final ServiceRepository serviceRepo;

    @GetMapping("/employe/{employeId}")
    @PreAuthorize("hasAnyRole('CHEF_SERVICE','RH')")
    public ResponseEntity<List<TestDtos.EvaluationDto>> getByEmploye(
            @PathVariable Long employeId,
            @AuthenticationPrincipal Utilisateur currentUser) {

        if ("CHEF_SERVICE".equals(currentUser.getRole())) {
            // Vérifier que l'employé appartient au service du chef
            Employe employe = employeRepo.findById(employeId)
                    .orElseThrow(() -> new RuntimeException("Employé introuvable"));
            boolean estResponsable = serviceRepo.findByResponsableId(currentUser.getId())
                    .stream().anyMatch(s -> s.getId().equals(employe.getServiceId()));
            if (!estResponsable) {
                return ResponseEntity.status(403).build();
            }
        }

        return ResponseEntity.ok(evaluationService.getByEmployeId(employeId));
    }

    @GetMapping("/service/{serviceId}")
    @PreAuthorize("hasAnyRole('CHEF_SERVICE','RH')")
    public ResponseEntity<List<TestDtos.EvaluationDto>> getByService(
            @PathVariable Long serviceId,
            @AuthenticationPrincipal Utilisateur currentUser) {

        if ("CHEF_SERVICE".equals(currentUser.getRole())) {
            boolean estResponsable = serviceRepo.findByResponsableId(currentUser.getId())
                    .stream().anyMatch(s -> s.getId().equals(serviceId));
            if (!estResponsable) {
                return ResponseEntity.status(403).build();
            }
        }

        return ResponseEntity.ok(evaluationService.getByServiceId(serviceId));
    }
}