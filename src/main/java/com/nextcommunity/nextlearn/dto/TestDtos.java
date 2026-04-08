package com.nextcommunity.nextlearn.dto;



import lombok.Data;
import java.util.List;

public class TestDtos {

    @Data
    public static class QuestionDto {
        private Long id;
        private String contenu;
        private String type;
        private String competenceNom;
        private String options; // Pour QCM : options séparées par |
    }

    @Data
    public static class TestEnCoursDto {
        private Long testId;
        private List<QuestionDto> questions;
    }

    @Data
    public static class ReponseRequest {
        private Long questionId;
        private String reponse;
    }

    @Data
    public static class EvaluationDto {
        private Long id;
        private Long employeId;
        private String employeNom;
        private String date;
        private Double score;
        private String statut;
    }
}