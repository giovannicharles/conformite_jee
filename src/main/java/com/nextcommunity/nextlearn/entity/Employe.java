package com.nextcommunity.nextlearn.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "employe")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employe {

    @Id
    private Long id;

    @Column(name = "poste_id")
    private Long posteId;

    @Column(name = "service_id")
    private Long serviceId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private Utilisateur utilisateur;
}
