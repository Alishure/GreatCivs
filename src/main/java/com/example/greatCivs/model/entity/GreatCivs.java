package com.example.greatCivs.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "greatCivs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GreatCivs {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String region;

    private int year;

    private double population;
}
