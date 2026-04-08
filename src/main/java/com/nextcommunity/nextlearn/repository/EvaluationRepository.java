package com.nextcommunity.nextlearn.repository;

import com.nextcommunity.nextlearn.entity.Evaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {
    List<Evaluation> findByEmployeId(Long employeId);

    @Query("SELECT e FROM Evaluation e WHERE e.employeId IN " +
            "(SELECT emp.id FROM Employe emp WHERE emp.serviceId = :serviceId)")
    List<Evaluation> findByServiceId(@Param("serviceId") Long serviceId);
}