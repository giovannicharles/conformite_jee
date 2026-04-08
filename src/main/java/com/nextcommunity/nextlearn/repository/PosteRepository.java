package com.nextcommunity.nextlearn.repository;

import com.nextcommunity.nextlearn.entity.Poste;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PosteRepository extends JpaRepository<Poste, Long> {
    List<Poste> findByServiceId(Long serviceId);
}
