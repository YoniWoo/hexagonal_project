package com.simplecash.domain.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Gerant {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
}
