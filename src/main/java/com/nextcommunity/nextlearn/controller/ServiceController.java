package com.nextcommunity.nextlearn.controller;

import com.nextcommunity.nextlearn.entity.Service;
import com.nextcommunity.nextlearn.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','CHEF_SERVICE','RH')")
public class ServiceController {

    private final ServiceRepository serviceRepo;

    @GetMapping
    public List<Service> getAll() {
        return serviceRepo.findAll();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Service> create(@RequestBody Service service) {
        return ResponseEntity.ok(serviceRepo.save(service));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Service> update(@PathVariable Long id, @RequestBody Service service) {
        Service existing = serviceRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Service introuvable"));
        existing.setNom(service.getNom());
        existing.setResponsableId(service.getResponsableId());
        return ResponseEntity.ok(serviceRepo.save(existing));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        serviceRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
