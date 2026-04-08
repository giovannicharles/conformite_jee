package com.nextcommunity.nextlearn.repository;

import com.nextcommunity.nextlearn.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByCompetenceId(Long competenceId);

    @Query(value = "SELECT * FROM question WHERE competence_id = :competenceId ORDER BY RAND() LIMIT :limit",
            nativeQuery = true)
    List<Question> findRandomByCompetenceId(@Param("competenceId") Long competenceId,
                                            @Param("limit") int limit);
}
