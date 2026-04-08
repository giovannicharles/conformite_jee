package com.nextcommunity.nextlearn.repository;

import com.nextcommunity.nextlearn.entity.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServiceRepository extends JpaRepository<Service, Long> {
    List<Service> findByResponsableId(Long responsableId);
}
