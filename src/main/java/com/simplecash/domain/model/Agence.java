package com.simplecash.domain.model;

import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Agence {
    private String id;
    private String nom;
    private String adresse;
    private String codePostal;
    private String ville;
    private String telephone;
    private LocalDate dateCreation;
    
    @Builder.Default
    private List<Conseiller> conseillers = new ArrayList<>();
    private Gerant gerant;
}

