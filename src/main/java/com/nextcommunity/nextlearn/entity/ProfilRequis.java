package com.nextcommunity.nextlearn.entity;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;

@Entity
@Table(name = "profil_requis")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@IdClass(ProfilRequis.ProfilRequisId.class)
public class ProfilRequis {

    @Id
    @Column(name = "poste_id")
    private Long posteId;

    @Id
    @Column(name = "competence_id")
    private Long competenceId;

    @Column(name = "niveau_requis", nullable = false)
    private Double niveauRequis;

    @Column(nullable = false)
    private Double coefficient;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProfilRequisId implements Serializable {
        private Long posteId;
        private Long competenceId;
    }
}