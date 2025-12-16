package com.simplecash.adapters.out.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "gerants")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GerantJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String email;
    private String telephone;
}
