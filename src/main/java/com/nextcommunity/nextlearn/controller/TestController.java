package com.nextcommunity.nextlearn.controller;

import com.nextcommunity.nextlearn.dto.TestDtos;
import com.nextcommunity.nextlearn.services.TestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tests")
@RequiredArgsConstructor
public class TestController {

    private final TestService testService;

    @PostMapping("/generer/{employeId}")
    @PreAuthorize("hasRole('EMPLOYE')")
    public ResponseEntity<TestDtos.TestEnCoursDto> generer(@PathVariable Long employeId) {
        return ResponseEntity.ok(testService.genererTest(employeId));
    }

    @GetMapping("/en-cours/{employeId}")
    @PreAuthorize("hasRole('EMPLOYE')")
    public ResponseEntity<TestDtos.TestEnCoursDto> getEnCours(@PathVariable Long employeId) {
        return ResponseEntity.ok(testService.getTestEnCours(employeId));
    }

    @PostMapping("/repondre/{testId}")
    @PreAuthorize("hasRole('EMPLOYE')")
    public ResponseEntity<Void> repondre(@PathVariable Long testId,
                                         @RequestBody TestDtos.ReponseRequest request) {
        testService.soumettrReponse(testId, request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/terminer/{testId}")
    @PreAuthorize("hasRole('EMPLOYE')")
    public ResponseEntity<Void> terminer(@PathVariable Long testId) {
        testService.terminerTest(testId);
        return ResponseEntity.ok().build();
    }
}
