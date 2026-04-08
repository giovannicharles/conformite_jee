package com.nextcommunity.nextlearn.repository;

import com.nextcommunity.nextlearn.entity.ProfilRequis;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProfilRequisRepository extends JpaRepository<ProfilRequis, ProfilRequis.ProfilRequisId> {
    List<ProfilRequis> findByPosteId(Long posteId);
    void deleteByPosteIdAndCompetenceId(Long posteId, Long competenceId);
}
