package com.simplecash.domain.model;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Conseiller {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    
    @Builder.Default
    private List<Client> clients = new ArrayList<>();
    private Agence agence;
}
