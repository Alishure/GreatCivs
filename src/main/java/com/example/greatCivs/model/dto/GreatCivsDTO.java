package com.example.greatCivs.model.dto;

import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class GreatCivsDTO {

    private Long id;
    private String name;
    private String region;
    private int year;
    private double population;

}
