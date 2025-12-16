package com.simplecash.domain.model;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Client {
    private Long id;
    private String nom;
    private String prenom;
    private String adresse;
    private String codePostal;
    private String ville;
    private String telephone;
    private String typeClient;
    
    @Builder.Default
    private List<Compte> comptes = new ArrayList<>();
    private Conseiller conseiller;
}
