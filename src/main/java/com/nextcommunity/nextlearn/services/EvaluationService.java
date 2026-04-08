package com.nextcommunity.nextlearn.services;

import com.nextcommunity.nextlearn.dto.TestDtos.*;
import com.nextcommunity.nextlearn.entity.*;
import com.nextcommunity.nextlearn.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EvaluationService {

    private final EvaluationRepository evaluationRepo;
    private final EmployeRepository employeRepo;
    private final UtilisateurRepository utilisateurRepo;

    public List<EvaluationDto> getByEmployeId(Long employeId) {
        return evaluationRepo.findByEmployeId(employeId)
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<EvaluationDto> getByServiceId(Long serviceId) {
        return evaluationRepo.findByServiceId(serviceId)
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    private EvaluationDto toDto(Evaluation e) {
        EvaluationDto dto = new EvaluationDto();
        dto.setId(e.getId());
        dto.setEmployeId(e.getEmployeId());
        dto.setDate(e.getDate().toString());
        dto.setScore(e.getScore());
        dto.setStatut(e.getStatut());
        utilisateurRepo.findById(e.getEmployeId())
                .ifPresent(u -> dto.setEmployeNom(u.getNom()));
        return dto;
    }
}