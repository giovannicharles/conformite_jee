package com.nextcommunity.nextlearn.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "question")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "competence_id", nullable = false)
    private Long competenceId;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String contenu;

    @Column(nullable = false)
    private String type; // QCM, TEXTE

    @Column(name = "bonne_reponse", columnDefinition = "TEXT")
    private String bonneReponse;

    // Pour les QCM : options séparées par | ex: "GET|POST|DELETE|PATCH"
    @Column(columnDefinition = "TEXT")
    private String options;

    private Integer difficulte; // 1-3
}