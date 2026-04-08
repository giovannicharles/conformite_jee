package com.nextcommunity.nextlearn.repository;

import com.nextcommunity.nextlearn.entity.Employe;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmployeRepository extends JpaRepository<Employe, Long> {
    List<Employe> findByServiceId(Long serviceId);
    List<Employe> findByPosteId(Long posteId);
}
