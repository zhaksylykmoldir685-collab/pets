package com.example.pets.model.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PetDTO {
    private Long id;
    private String name;
    private String type;
    private int age;
    private int weight;
    private int price;
}
