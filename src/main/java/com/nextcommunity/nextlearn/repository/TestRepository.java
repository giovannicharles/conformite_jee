package com.nextcommunity.nextlearn.repository;

import com.nextcommunity.nextlearn.entity.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TestRepository extends JpaRepository<Test, Long> {
    Optional<Test> findByEmployeIdAndStatut(Long employeId, String statut);
    List<Test> findByEmployeId(Long employeId);
}