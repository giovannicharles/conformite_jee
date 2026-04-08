package com.nextcommunity.nextlearn.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "poste")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Poste {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    private String description;

    @Column(name = "service_id")
    private Long serviceId;
}