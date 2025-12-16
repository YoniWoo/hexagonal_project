package com.simplecash.adapters.out.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "conseillers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConseillerJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String email;
    private String telephone;

    @ManyToOne
    @JoinColumn(name = "agence_id")
    private AgenceJpaEntity agence;

    @OneToMany(mappedBy = "conseiller", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ClientJpaEntity> clients = new ArrayList<>();
}
