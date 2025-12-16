package com.simplecash.adapters.out.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "agences")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgenceJpaEntity {

    @Id
    private String id;

    private String nom;
    private String adresse;
    private String codePostal;
    private String ville;
    private String telephone;
    private LocalDate dateCreation;

    @ManyToOne
    @JoinColumn(name = "gerant_id")
    private GerantJpaEntity gerant;

    @OneToMany(mappedBy = "agence", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ConseillerJpaEntity> conseillers = new ArrayList<>();
}

