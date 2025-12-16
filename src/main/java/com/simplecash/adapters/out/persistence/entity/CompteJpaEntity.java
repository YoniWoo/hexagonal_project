package com.simplecash.adapters.out.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "comptes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompteJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private String typeCompte;
    private BigDecimal solde;
    private LocalDate dateOuverture;
    private LocalDate dateFermeture;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private ClientJpaEntity client;
}

