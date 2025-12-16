package com.simplecash.domain.model;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Compte {
    private Long id;
    private String numero;
    private String typeCompte;
    private BigDecimal solde;
    private LocalDate dateOuverture;
    private LocalDate dateFermeture;
    
    private Client client;
}

