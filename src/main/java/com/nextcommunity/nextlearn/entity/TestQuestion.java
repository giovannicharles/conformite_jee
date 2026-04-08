package com.nextcommunity.nextlearn.entity;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;

@Entity
@Table(name = "test_question")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@IdClass(TestQuestion.TestQuestionId.class)
public class TestQuestion {

    @Id
    @Column(name = "test_id")
    private Long testId;

    @Id
    @Column(name = "question_id")
    private Long questionId;

    @Column(name = "reponse_employe", columnDefinition = "TEXT")
    private String reponseEmploye;

    @Column(name = "est_correct")
    private Boolean estCorrect;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TestQuestionId implements Serializable {
        private Long testId;
        private Long questionId;
    }
}
